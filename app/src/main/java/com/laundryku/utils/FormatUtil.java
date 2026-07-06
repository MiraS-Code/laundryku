package com.laundryku.utils;

import java.text.NumberFormat;
import java.util.Locale;

public class FormatUtil {
    public static String formatRupiah(int harga) {
        Locale localeID = new Locale("in", "ID");
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(localeID);
        return formatRupiah.format(harga).replace(",00", "");
    }
}