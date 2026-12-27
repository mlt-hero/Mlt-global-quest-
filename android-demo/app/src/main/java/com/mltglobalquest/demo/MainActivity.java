package com.mltglobalquest.demo;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.widget.Toast;

public class MainActivity extends Activity {
    private WebView webView;
    private FrameLayout root;
    private ImageView splashLogo;
    private static final String DEMO_URL = "https://mlt-global-quest-6erk8zyqy-mlt-hero.vercel.app/sales-demo.html";

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        getWindow().setStatusBarColor(0xFF030A18);
        getWindow().setNavigationBarColor(0xFF030A18);

        root = new FrameLayout(this);
        root.setBackgroundColor(0xFF030A18);

        webView = new WebView(this);
        webView.setBackgroundColor(0xFF030A18);
        webView.setVisibility(View.INVISIBLE);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return false;
            }
            @Override public void onPageFinished(WebView view, String url) {
                webView.setVisibility(View.VISIBLE);
                if (splashLogo != null) {
                    root.removeView(splashLogo);
                    splashLogo = null;
                }
            }
            @Override public void onReceivedError(WebView view, WebResourceRequest request, android.webkit.WebResourceError error) {
                if (request.isForMainFrame()) {
                    Toast.makeText(MainActivity.this, "Internet connection required to load the demo.", Toast.LENGTH_LONG).show();
                    webView.setVisibility(View.VISIBLE);
                    if (splashLogo != null) {
                        root.removeView(splashLogo);
                        splashLogo = null;
                    }
                }
            }
        });

        root.addView(webView, new FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

        splashLogo = new ImageView(this);
        splashLogo.setImageResource(com.mltglobalquest.demo.R.drawable.app_logo);
        splashLogo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams splashParams = new FrameLayout.LayoutParams(
            (int)(getResources().getDisplayMetrics().widthPixels * 0.78f),
            (int)(getResources().getDisplayMetrics().widthPixels * 0.78f));
        splashParams.gravity = Gravity.CENTER;
        root.addView(splashLogo, splashParams);

        setContentView(root);
        webView.loadUrl(DEMO_URL);
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
}
