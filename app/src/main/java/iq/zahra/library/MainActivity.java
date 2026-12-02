package iq.zahra.library;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.*;
import android.widget.FrameLayout;
public class MainActivity extends Activity {
 WebView webView;
 ValueCallback<Uri[]> fileCallback;
 static final int FILE_REQUEST=4102;
 @Override public void onCreate(Bundle b) {
  super.onCreate(b);
  getWindow().setStatusBarColor(0xFF101114);
  getWindow().setNavigationBarColor(0xFF101114);
  webView=new WebView(this);
  webView.setBackgroundColor(0xFF101114);
  WebSettings s=webView.getSettings();
  s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
  s.setAllowFileAccess(true); s.setAllowContentAccess(true);
  s.setDatabaseEnabled(true); s.setBuiltInZoomControls(false);
  s.setDisplayZoomControls(false);
  webView.setOverScrollMode(View.OVER_SCROLL_NEVER);
  webView.setWebViewClient(new WebViewClient() {
   @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
    String h=r.getUrl().getHost();
    return h!=null && !(h.equals("localhost") || h.endsWith("cdnjs.cloudflare.com") || h.endsWith("fonts.googleapis.com") || h.endsWith("fonts.gstatic.com"));
   }
  });
  webView.setWebChromeClient(new WebChromeClient() {
   @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
    if(fileCallback!=null) fileCallback.onReceiveValue(null);
    fileCallback=cb;
    Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);
    i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("*/*");
    i.putExtra(Intent.EXTRA_MIME_TYPES,new String[]{"application/pdf","application/x-font-ttf","font/ttf","application/x-font-opentype","font/otf","application/octet-stream"});
    startActivityForResult(i,FILE_REQUEST);
    return true;
   }
  });
  setContentView(webView,new FrameLayout.LayoutParams(-1,-1));
  webView.loadUrl("file:///android_asset/index.html");
 }
 @Override protected void onActivityResult(int q,int r,Intent d) {
  super.onActivityResult(q,r,d);
  if(q==FILE_REQUEST && fileCallback!=null) {
   Uri[] a=r==RESULT_OK && d!=null && d.getData()!=null ? new Uri[]{d.getData()} : null;
   fileCallback.onReceiveValue(a); fileCallback=null;
  }
 }
 @Override public void onBackPressed() {
  if(webView!=null && webView.canGoBack()) webView.goBack(); else super.onBackPressed();
 }
 @Override protected void onDestroy() {
  if(webView!=null) { webView.destroy(); webView=null; }
  super.onDestroy();
 }
}
