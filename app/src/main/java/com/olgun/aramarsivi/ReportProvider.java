package com.olgun.aramarsivi;
import android.content.*;import android.database.*;import android.net.Uri;import android.os.*;import java.io.*;
public class ReportProvider extends ContentProvider {
 public boolean onCreate(){return true;}
 File file(Uri u){String n=u.getLastPathSegment();if(!"Arama-Arsivi.pdf".equals(n)&&!"Arama-Arsivi.xlsx".equals(n))throw new IllegalArgumentException();return new File(getContext().getCacheDir(),n);}
 public String getType(Uri u){return file(u).getName().endsWith(".pdf")?"application/pdf":"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";}
 public ParcelFileDescriptor openFile(Uri u,String mode)throws FileNotFoundException{if(!"r".equals(mode))throw new FileNotFoundException();return ParcelFileDescriptor.open(file(u),ParcelFileDescriptor.MODE_READ_ONLY);}
 public Cursor query(Uri u,String[] p,String s,String[] a,String o){File f=file(u);MatrixCursor c=new MatrixCursor(new String[]{"_display_name","_size"});c.addRow(new Object[]{f.getName(),f.length()});return c;}
 public Uri insert(Uri u,ContentValues v){throw new UnsupportedOperationException();}public int delete(Uri u,String s,String[] a){throw new UnsupportedOperationException();}public int update(Uri u,ContentValues v,String s,String[] a){throw new UnsupportedOperationException();}
}