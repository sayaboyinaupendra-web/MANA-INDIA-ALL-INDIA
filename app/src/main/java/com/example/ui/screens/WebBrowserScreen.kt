package com.example.ui.screens

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.net.http.SslError
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.RenderProcessGoneDetail
import android.webkit.SslErrorHandler
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.OpenInBrowser
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.R
import com.example.data.AppLanguage
import com.example.data.GovernmentPortal
import com.example.data.PreferencesRepository
import com.example.ui.strings.AppStrings

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebBrowserScreen(
    portal: GovernmentPortal,
    language: AppLanguage,
    isBookmarked: Boolean,
    strings: AppStrings,
    onClose: () -> Unit,
    onToggleBookmark: () -> Unit,
    onCopyUrl: (String) -> Unit,
    onShareUrl: (String, String) -> Unit,
    onOpenExternal: (String) -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var webViewRef by remember { mutableStateOf<WebView?>(null) }
    var webViewGeneration by remember { mutableIntStateOf(0) }
    var currentUrl by remember(portal.id) { mutableStateOf(portal.url) }
    var pageProgress by remember { mutableIntStateOf(0) }
    var isLoading by remember { mutableStateOf(true) }
    var canGoBack by remember { mutableStateOf(false) }
    var canGoForward by remember { mutableStateOf(false) }
    var hasError by remember { mutableStateOf(false) }
    var isSslError by remember { mutableStateOf(false) }
    var rendererCrashed by remember { mutableStateOf(false) }
    var showSlowHint by remember { mutableStateOf(false) }

    val displayDomain = remember(currentUrl) {
        PreferencesRepository.extractDomain(currentUrl)
    }
    val isHttps = remember(currentUrl) {
        currentUrl.startsWith("https://", ignoreCase = true)
    }

    LaunchedEffect(isLoading, hasError, currentUrl) {
        if (isLoading && !hasError) {
            showSlowHint = false
            delay(5000L)
            if (isLoading && !hasError) {
                showSlowHint = true
            }
        } else {
            showSlowHint = false
        }
    }

    BackHandler {
        val wv = webViewRef
        if (!rendererCrashed && wv != null && wv.canGoBack()) {
            wv.goBack()
        } else {
            onClose()
        }
    }

    DisposableEffect(lifecycleOwner, webViewRef) {
        val observer = LifecycleEventObserver { _, event ->
            val wv = webViewRef ?: return@LifecycleEventObserver
            when (event) {
                Lifecycle.Event.ON_RESUME -> wv.onResume()
                Lifecycle.Event.ON_PAUSE -> wv.onPause()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top Browser Toolbar
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.statusBars)
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onClose,
                            modifier = Modifier.testTag("browser_close_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = stringResource(R.string.cd_close_browser)
                            )
                        }

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 4.dp)
                        ) {
                            Text(
                                text = portal.localizedTitle(language),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (isHttps && !isSslError) {
                                    Icon(
                                        imageVector = Icons.Outlined.Lock,
                                        contentDescription = stringResource(R.string.cd_verified_https),
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(12.dp)
                                    )
                                }
                                Text(
                                    text = displayDomain,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSslError) {
                                        MaterialTheme.colorScheme.error
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        IconButton(
                            onClick = onToggleBookmark,
                            modifier = Modifier.testTag("browser_bookmark_button")
                        ) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = if (isBookmarked) {
                                    stringResource(R.string.cd_unbookmark_portal)
                                } else {
                                    stringResource(R.string.cd_bookmark_portal)
                                },
                                tint = if (isBookmarked) {
                                    MaterialTheme.colorScheme.secondary
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }

                        IconButton(
                            onClick = { onOpenExternal(currentUrl) },
                            modifier = Modifier.testTag("browser_open_external_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.OpenInBrowser,
                                contentDescription = stringResource(R.string.cd_browser_external)
                            )
                        }
                    }

                    AnimatedVisibility(visible = isLoading && pageProgress in 1..99) {
                        LinearProgressIndicator(
                            progress = { pageProgress / 100f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(3.dp),
                            color = MaterialTheme.colorScheme.secondary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    }
                    AnimatedVisibility(visible = showSlowHint && isLoading && !hasError) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = strings.browserSlowHint,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                OutlinedButton(
                                    onClick = { onOpenExternal(currentUrl) },
                                    modifier = Modifier.testTag("browser_slow_external_button")
                                ) {
                                    Text(
                                        text = strings.openInBrowser,
                                        style = MaterialTheme.typography.labelMedium,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                }
            }

            // Main WebView area or friendly error state
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                key(portal.id, webViewGeneration) {
                    AndroidView(
                        factory = { ctx ->
                            WebView(ctx).apply {
                                settings.javaScriptEnabled = true
                                settings.domStorageEnabled = true
                                settings.databaseEnabled = true
                                settings.loadsImagesAutomatically = true
                                settings.blockNetworkImage = false
                                settings.cacheMode = WebSettings.LOAD_DEFAULT
                                settings.allowFileAccess = false
                                settings.allowContentAccess = true
                                settings.builtInZoomControls = true
                                settings.displayZoomControls = false
                                settings.loadWithOverviewMode = true
                                settings.useWideViewPort = true
                                settings.mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
                                settings.mediaPlaybackRequiresUserGesture = true
                                // Strip "; wv" & "Version/X.X" so Indian .gov.in / .nic.in portals
                                // treat this like standard mobile Chrome instead of blocking embedded views.
                                try {
                                    val defaultUa = settings.userAgentString
                                    val cleanUa = defaultUa
                                        .replace("; wv", "")
                                        .replace(Regex("Version/[0-9.]+\\s*"), "")
                                    if (cleanUa.isNotBlank()) {
                                        settings.userAgentString = cleanUa
                                    }
                                } catch (_: Exception) {
                                    // Keep default UA if customization fails on device WebView
                                }
                                // Keep target="_blank" and window.open() links strictly inside this SAME WebView
                                // without spawning extra Chromium renderer processes.
                                settings.setSupportMultipleWindows(false)
                                settings.javaScriptCanOpenWindowsAutomatically = true

                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                    setRendererPriorityPolicy(
                                        WebView.RENDERER_PRIORITY_IMPORTANT,
                                        /* waivedWhenNotVisible = */ true
                                    )
                                }

                                CookieManager.getInstance().setAcceptCookie(true)
                                CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)

                                setDownloadListener { downloadUrl, _, _, _, _ ->
                                    try {
                                        context.startActivity(
                                            Intent(Intent.ACTION_VIEW, Uri.parse(downloadUrl))
                                        )
                                    } catch (_: Exception) {
                                        onOpenExternal(downloadUrl)
                                    }
                                }

                                webChromeClient = object : WebChromeClient() {
                                    override fun onProgressChanged(view: WebView?, newProgress: Int) {
                                        pageProgress = newProgress
                                        if (newProgress >= 100) {
                                            isLoading = false
                                        }
                                    }
                                }

                                webViewClient = object : WebViewClient() {
                                    override fun shouldOverrideUrlLoading(
                                        view: WebView?,
                                        request: WebResourceRequest?
                                    ): Boolean {
                                        val uri = request?.url ?: return false
                                        val scheme = uri.scheme?.lowercase() ?: return false
                                        return if (scheme == "http" || scheme == "https") {
                                            false
                                        } else {
                                            try {
                                                context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                                            } catch (_: Exception) {
                                                // Ignore unhandled external scheme safely
                                            }
                                            true
                                        }
                                    }

                                    override fun onPageStarted(
                                        view: WebView?,
                                        url: String?,
                                        favicon: Bitmap?
                                    ) {
                                        super.onPageStarted(view, url, favicon)
                                        if (!isLoading) isLoading = true
                                        if (hasError) hasError = false
                                        if (isSslError) isSslError = false
                                        if (rendererCrashed) rendererCrashed = false
                                        if (!url.isNullOrBlank() && url != currentUrl) currentUrl = url
                                        val back = view?.canGoBack() == true
                                        val fwd = view?.canGoForward() == true
                                        if (back != canGoBack) canGoBack = back
                                        if (fwd != canGoForward) canGoForward = fwd
                                    }

                                    override fun onPageFinished(view: WebView?, url: String?) {
                                        super.onPageFinished(view, url)
                                        if (isLoading) isLoading = false
                                        showSlowHint = false
                                        if (!url.isNullOrBlank() && url != currentUrl) currentUrl = url
                                        val back = view?.canGoBack() == true
                                        val fwd = view?.canGoForward() == true
                                        if (back != canGoBack) canGoBack = back
                                        if (fwd != canGoForward) canGoForward = fwd
                                    }

                                    override fun onReceivedError(
                                        view: WebView?,
                                        request: WebResourceRequest?,
                                        error: WebResourceError?
                                    ) {
                                        super.onReceivedError(view, request, error)
                                        if (request?.isForMainFrame == true) {
                                            val code = error?.errorCode ?: ERROR_UNKNOWN
                                            val isFatalError = code == ERROR_HOST_LOOKUP ||
                                                code == ERROR_CONNECT ||
                                                code == ERROR_TIMEOUT ||
                                                code == ERROR_FAILED_SSL_HANDSHAKE ||
                                                code == ERROR_IO ||
                                                code == ERROR_BAD_URL ||
                                                code == ERROR_UNSUPPORTED_SCHEME
                                            if (isFatalError) {
                                                hasError = true
                                                isLoading = false
                                                showSlowHint = false
                                            }
                                        }
                                    }

                                    override fun onReceivedSslError(
                                        view: WebView?,
                                        handler: SslErrorHandler?,
                                        error: SslError?
                                    ) {
                                        // Never bypass SSL verification errors — cancel safely and inform user.
                                        handler?.cancel()
                                        isSslError = true
                                        hasError = true
                                        isLoading = false
                                    }

                                    override fun onRenderProcessGone(
                                        view: WebView?,
                                        detail: RenderProcessGoneDetail?
                                    ): Boolean {
                                        // Handle renderer crash gracefully without killing the host app process
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                            rendererCrashed = true
                                            hasError = true
                                            isLoading = false
                                            canGoBack = false
                                            canGoForward = false
                                            webViewRef = null
                                            return true
                                        }
                                        return false
                                    }
                                }

                                loadUrl(currentUrl)
                                webViewRef = this
                            }
                        },
                        onRelease = { webView ->
                            if (webViewRef === webView) {
                                webViewRef = null
                            }
                            try {
                                webView.stopLoading()
                                webView.onPause()
                                webView.webChromeClient = null
                                webView.webViewClient = WebViewClient()
                                (webView.parent as? ViewGroup)?.removeView(webView)
                                Handler(Looper.getMainLooper()).post {
                                    try {
                                        webView.removeAllViews()
                                        webView.destroy()
                                    } catch (_: Exception) {
                                        // Ignore teardown race on crashed renderer
                                    }
                                }
                            } catch (_: Exception) {
                                // Ignore teardown race on crashed renderer
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }

                if (hasError) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f),
                                modifier = Modifier.size(68.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Outlined.ErrorOutline,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(34.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = if (isSslError) strings.sslWarningTitle else strings.browserErrorTitle,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (isSslError) strings.sslWarningBody else strings.browserErrorSubtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(20.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                if (!isSslError) {
                                    Button(
                                        onClick = {
                                            hasError = false
                                            isLoading = true
                                            if (rendererCrashed) {
                                                rendererCrashed = false
                                                webViewGeneration += 1
                                            } else {
                                                webViewRef?.reload()
                                            }
                                        },
                                        modifier = Modifier.testTag("browser_retry_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.Refresh,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(strings.retry)
                                    }
                                }
                                OutlinedButton(
                                    onClick = { onOpenExternal(currentUrl) },
                                    modifier = Modifier.testTag("browser_error_external_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.OpenInBrowser,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(strings.openInBrowser)
                                }
                            }
                        }
                    }
                }
            }

            // Bottom Browser Controls Bar
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.navigationBars)
            ) {
                Column {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { webViewRef?.goBack() },
                            enabled = canGoBack,
                            modifier = Modifier.testTag("browser_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = stringResource(R.string.cd_browser_back)
                            )
                        }
                        IconButton(
                            onClick = { webViewRef?.goForward() },
                            enabled = canGoForward,
                            modifier = Modifier.testTag("browser_forward_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = stringResource(R.string.cd_browser_forward)
                            )
                        }
                        IconButton(
                            onClick = {
                                hasError = false
                                isSslError = false
                                isLoading = true
                                if (rendererCrashed || webViewRef == null) {
                                    rendererCrashed = false
                                    webViewGeneration += 1
                                } else {
                                    webViewRef?.reload()
                                }
                            },
                            modifier = Modifier.testTag("browser_reload_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Refresh,
                                contentDescription = stringResource(R.string.cd_browser_reload)
                            )
                        }
                        IconButton(
                            onClick = { onCopyUrl(currentUrl) },
                            modifier = Modifier.testTag("browser_copy_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = stringResource(R.string.cd_browser_copy)
                            )
                        }
                        IconButton(
                            onClick = { onShareUrl(portal.localizedTitle(language), currentUrl) },
                            modifier = Modifier.testTag("browser_share_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Share,
                                contentDescription = stringResource(R.string.cd_browser_share)
                            )
                        }
                    }
                }
            }
        }
    }
}
