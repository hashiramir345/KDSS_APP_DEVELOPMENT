package com.kdss.portal;
import org.junit.Test;
import java.util.Calendar;
import static org.junit.Assert.assertEquals;
public class AttendanceRecordsTest {
    @Test public void termTotalsMatchCalendar() {
        AttendanceRecords records = new AttendanceRecords();
        Calendar day = Calendar.getInstance();
        day.clear();day.set(2026, Calendar.SEPTEMBER, 21);
        int present=0,absent=0;
        for(int i=0;i<100;i++,day.add(Calendar.DATE,1)){
            String s=records.status(day);
            if(s.equals("P"))present++;
            if(s.equals("A"))absent++;
        }
        assertEquals(47,present);assertEquals(3,absent);
        assertEquals(present,records.present());assertEquals(absent,records.absent());assertEquals(94,records.percentage());
    }
}
