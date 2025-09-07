package com.zaaach.citypicker.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Environment;

import com.zaaach.citypicker.model.City;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static com.zaaach.citypicker.db.DBConfig.COLUMN_C_NAME;
import static com.zaaach.citypicker.db.DBConfig.COLUMN_C_PINYIN;
import static com.zaaach.citypicker.db.DBConfig.COLUMN_C_COUNTRY_ID;
import static com.zaaach.citypicker.db.DBConfig.COLUMN_C_HAVE_CHILD;
import static com.zaaach.citypicker.db.DBConfig.LATEST_DB_NAME;
import static com.zaaach.citypicker.db.DBConfig.TABLE_NAME;

/**
 * Author Bro0cL on 2016/1/26.
 */
public class DBManager {
    private String DB_PATH;

    public DBManager(Context context) {
        DB_PATH = File.separator + "data"
                + Environment.getDataDirectory().getAbsolutePath() + File.separator
                + context.getPackageName() + File.separator + "databases" + File.separator;
        SQLiteDatabase db = SQLiteDatabase.openOrCreateDatabase(DB_PATH + LATEST_DB_NAME, null);
        db.execSQL("create table if not exists " + TABLE_NAME + "(id integer primary key," +
                COLUMN_C_NAME + " text," +
                COLUMN_C_PINYIN + " text," +
                COLUMN_C_COUNTRY_ID + " text," +
                COLUMN_C_HAVE_CHILD + " text)");
    }

    /**
     * 保存国家
     *
     * @param countries
     */
    public void saveCountries(List<City> countries) {
        SQLiteDatabase db = SQLiteDatabase.openOrCreateDatabase(DB_PATH + LATEST_DB_NAME, null);
        String sql = "insert into " + TABLE_NAME + "(" +
                COLUMN_C_NAME + "," +
                COLUMN_C_PINYIN + "," +
                COLUMN_C_COUNTRY_ID + "," +
                COLUMN_C_HAVE_CHILD + ") values(?,?,?,?)";
        SQLiteStatement stat = db.compileStatement(sql);
        db.beginTransaction();
        try {
            db.execSQL("delete from " + TABLE_NAME);
            for (int i = 0; i < countries.size(); i++) {
                stat.bindString(1, countries.get(i).getName());
                stat.bindString(2, countries.get(i).getPinyin());
                stat.bindString(3, countries.get(i).getCountryId());
                stat.bindString(4, countries.get(i).getIsHaveChild());
                stat.executeInsert();
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            db.endTransaction();
            db.close();
            throw e;
        }
        db.endTransaction();
        db.close();
    }

    public List<City> getAllCities() {
        SQLiteDatabase db = SQLiteDatabase.openOrCreateDatabase(DB_PATH + LATEST_DB_NAME, null);
        Cursor cursor = db.rawQuery("select * from " + TABLE_NAME + " order by c_pinyin", null);
        List<City> result = new ArrayList<>();
        City city;
        while (cursor.moveToNext()) {
            String name = cursor.getString(cursor.getColumnIndex(COLUMN_C_NAME));
            String pinyin = cursor.getString(cursor.getColumnIndex(COLUMN_C_PINYIN));
            String countryId = cursor.getString(cursor.getColumnIndex(COLUMN_C_COUNTRY_ID));
            String isHaveChild = cursor.getString(cursor.getColumnIndex(COLUMN_C_HAVE_CHILD));
            city = new City(name, pinyin);
            city.setCountryId(countryId);
            city.setIsHaveChild(isHaveChild);
            result.add(city);
        }
        cursor.close();
        db.close();
//        Collections.sort(result, new CityComparator());
        City citySharp = result.get(0);
        if ("#".equals(citySharp.getPinyin())) {
            result.remove(0);
            result.add(citySharp);
        }
        return result;
    }

    public List<City> searchCity(final String keyword) {
        String sql = "select * from " + TABLE_NAME + " where "
                + COLUMN_C_NAME + " like ? " + "or "
                + COLUMN_C_PINYIN + " like ? ";
        SQLiteDatabase db = SQLiteDatabase.openOrCreateDatabase(DB_PATH + LATEST_DB_NAME, null);
        Cursor cursor = db.rawQuery(sql, new String[]{"%" + keyword + "%", keyword + "%"});

        List<City> result = new ArrayList<>();
        while (cursor.moveToNext()) {
            String name = cursor.getString(cursor.getColumnIndex(COLUMN_C_NAME));
            String pinyin = cursor.getString(cursor.getColumnIndex(COLUMN_C_PINYIN));
            String countryId = cursor.getString(cursor.getColumnIndex(COLUMN_C_COUNTRY_ID));
            String isHaveChild = cursor.getString(cursor.getColumnIndex(COLUMN_C_HAVE_CHILD));
            City city = new City(name, pinyin);
            city.setCountryId(countryId);
            city.setIsHaveChild(isHaveChild);
            result.add(city);
        }
        cursor.close();
        db.close();
        CityComparator comparator = new CityComparator();
        Collections.sort(result, comparator);
        return result;
    }

    /**
     * sort by a-z
     */
    private class CityComparator implements Comparator<City> {
        @Override
        public int compare(City lhs, City rhs) {
            String a = lhs.getPinyin().substring(0, 1);
            String b = rhs.getPinyin().substring(0, 1);
            return a.compareTo(b);
        }
    }
}
