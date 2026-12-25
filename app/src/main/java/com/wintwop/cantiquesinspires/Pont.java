package com.wintwop.cantiquesinspires;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.JavascriptInterface;

import java.io.File;
import java.io.FileOutputStream;

/** Fonctions Android appelées par la page (window.Android). */
public class Pont {
    final MainActivity a;

    Pont(MainActivity a) { this.a = a; }

    @JavascriptInterface
    public void partager(String titre, String texte) {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_SUBJECT, titre);
        i.putExtra(Intent.EXTRA_TEXT, texte);
        a.startActivity(Intent.createChooser(i, titre));
    }

    @JavascriptInterface
    public void ouvrir(String url) {
        try {
            a.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Exception e) {
            // aucune application pour ouvrir ce lien
        }
    }

    @JavascriptInterface
    public boolean sombre() {
        return (a.getResources().getConfiguration().uiMode & 48) == 32;
    }

    @JavascriptInterface
    public void eveil(boolean oui) { a.runOnUiThread(new Action(a, 0, oui)); }

    @JavascriptInterface
    public void barres(boolean sombre) { a.runOnUiThread(new Action(a, 1, sombre)); }

    @JavascriptInterface
    public void projection(boolean oui) { a.runOnUiThread(new Action(a, 3, oui)); }

    @JavascriptInterface
    public void quitter() { a.runOnUiThread(new Action(a, 2, true)); }

    /** Envoie un petit fichier texte, par exemple sur WhatsApp. */
    @JavascriptInterface
    public void fichier(String nom, String texte) {
        try {
            FileOutputStream f = new FileOutputStream(new File(a.getCacheDir(), Fichier.CACHE));
            try {
                f.write(texte.getBytes("UTF-8"));
            } finally {
                f.close();
            }
            Uri u = new Uri.Builder().scheme("content")
                    .authority(a.getPackageName() + ".fichier").appendPath(nom).build();
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("text/plain");
            i.putExtra(Intent.EXTRA_STREAM, u);
            i.setClipData(ClipData.newRawUri(nom, u));
            i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            Intent c = Intent.createChooser(i, nom);
            c.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            a.startActivity(c);
        } catch (Exception e) {
            partager(nom, texte);
        }
    }

    @JavascriptInterface
    public String recu() {
        String t = a.recu;
        a.recu = "";
        return t;
    }

    @JavascriptInterface
    public String coller() {
        try {
            ClipboardManager m = (ClipboardManager) a.getSystemService(Context.CLIPBOARD_SERVICE);
            return m.getPrimaryClip().getItemAt(0).coerceToText(a).toString();
        } catch (Exception e) {
            return "";
        }
    }
}
