package com.example.webview;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    WebView wv1;
    EditText etURL;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        wv1=findViewById(R.id.wv1);
        etURL=findViewById(R.id.etURL);
        wv1.setWebViewClient(new myWebView());
        wv1.getSettings().setJavaScriptEnabled(true);
        wv1.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);
        wv1.loadUrl("https://www.pubgmobile.com/en/event/newera/");
    }

    public void btnGo(View view) {
        LoadURL(etURL.getText().toString());
    }

    String url;
    void LoadURL(String url){
        url=url;
        this.url=url;
        wv1.loadUrl(url);
    }

    public void btnBack(View view) {
        wv1.goBack();
    }

    public void btnForward(View view) {
        wv1.goForward();
    }

    private class myWebView extends WebViewClient{

        @Override
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request){
            view.loadUrl(url);
            return true;
        }

    }
}