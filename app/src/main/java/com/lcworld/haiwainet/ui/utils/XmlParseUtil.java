package com.lcworld.haiwainet.ui.utils;

import com.lcworld.haiwainet.ui.home.bean.Tag;

import org.xml.sax.XMLReader;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class XmlParseUtil {
    public static Tag parseStart(XMLReader xmlReader) {
        Map<String, String> attibute = new HashMap<>();
        Tag tag = null;
        try {
            Field elementField = xmlReader.getClass().getDeclaredField("theNewElement");
            elementField.setAccessible(true);
            Object element = elementField.get(xmlReader);
            Field attsField = element.getClass().getDeclaredField("theAtts");
            attsField.setAccessible(true);
            Object atts = attsField.get(element);
            Field dataField = atts.getClass().getDeclaredField("data");
            dataField.setAccessible(true);
            String[] data = (String[]) dataField.get(atts);
            Field lengthField = atts.getClass().getDeclaredField("length");
            lengthField.setAccessible(true);
            int len = (Integer) lengthField.get(atts);
            for (int i = 0; i < len; i++) {
                attibute.put(data[i * 5 + 1], data[i * 5 + 4]);
            }
            if (attibute.size() > 0) {
                tag = new Tag();
                if (attibute.size() == 2) {
                    tag.setData_id(attibute.get("data_id"));
                    tag.setData_type(attibute.get("data_type"));
                } else if (attibute.size() == 3) {
                    tag.setData_type(attibute.get("data_type"));
                    tag.setData_mediaId(attibute.get("data_mediaid"));
                    tag.setData_mediaType(attibute.get("data_mediatype"));
                }
            }
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }

        return tag;
    }
}
