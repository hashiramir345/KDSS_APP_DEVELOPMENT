package com.kdss.portal;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** Initial local project records; replace with authorized school records in deployment. */
public final class AttendanceRecords {
    private final Map<String, String> records=new LinkedHashMap<>();
    public AttendanceRecords(){
        Calendar day=Calendar.getInstance(); day.clear();day.set(2026,Calendar.SEPTEMBER,21);
        for(int n=0;n<50;day.add(Calendar.DAY_OF_MONTH,1)){
            int weekday=day.get(Calendar.DAY_OF_WEEK);
            if(weekday==Calendar.SUNDAY||weekday==Calendar.SATURDAY)continue;
            records.put(key(day), n==8||n==22||n==41?"A":"P"); n++;
        }
    }
    private String key(Calendar c){return String.format(Locale.ROOT,"%04d-%02d-%02d",c.get(Calendar.YEAR),c.get(Calendar.MONTH)+1,c.get(Calendar.DAY_OF_MONTH));}
    public String status(Calendar c){String result=records.get(key(c));return result==null?"—":result;}
    public int present(){int n=0;for(String s:records.values())if(s.equals("P"))n++;return n;}
    public int absent(){return records.size()-present();}
    public int percentage(){return records.isEmpty()?0:Math.round(100f*present()/records.size());}
}
