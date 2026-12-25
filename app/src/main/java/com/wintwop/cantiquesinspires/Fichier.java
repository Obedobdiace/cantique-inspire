package com.wintwop.cantiquesinspires;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;

import java.io.File;
import java.io.FileNotFoundException;

/** Donne accès, en lecture seule, au dernier fichier partagé. */
public class Fichier extends ContentProvider {
    static final String CACHE = "partage.txt";

    private File f() { return new File(getContext().getCacheDir(), CACHE); }

    @Override
    public boolean onCreate() { return true; }

    @Override
    public String getType(Uri u) { return "text/plain"; }

    @Override
    public ParcelFileDescriptor openFile(Uri u, String mode) throws FileNotFoundException {
        return ParcelFileDescriptor.open(f(), ParcelFileDescriptor.MODE_READ_ONLY);
    }

    @Override
    public Cursor query(Uri u, String[] colonnes, String s, String[] args, String tri) {
        String[] c = colonnes != null ? colonnes : new String[] {"_display_name", "_size"};
        Object[] v = new Object[c.length];
        for (int i = 0; i < c.length; i++) {
            if ("_display_name".equals(c[i])) v[i] = u.getLastPathSegment();
            else if ("_size".equals(c[i])) v[i] = Long.valueOf(f().length());
            else if ("mime_type".equals(c[i])) v[i] = "text/plain";
        }
        MatrixCursor m = new MatrixCursor(c, 1);
        m.addRow(v);
        return m;
    }

    @Override
    public Uri insert(Uri u, ContentValues v) { return null; }

    @Override
    public int delete(Uri u, String s, String[] a) { return 0; }

    @Override
    public int update(Uri u, ContentValues v, String s, String[] a) { return 0; }
}
