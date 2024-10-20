package fr.univ_lyon1.info.m1.microblog.model;

import javax.xml.crypto.Data;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class RecentPostStrategy implements ScoreStrategy{
    @Override
    public int calculateScore(Message m) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.HOUR, -24);
        Date dateMinus24Hours = calendar.getTime();

        Calendar calendare = Calendar.getInstance();
        calendare.add(Calendar.DAY_OF_MONTH, -7);
        Date dateMinus7days = calendare.getTime();

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMMMM yyyy HH:mm:ss.SSSZ");
        try {
            Date messageDate = simpleDateFormat.parse(m.getDatePublish());
            if(messageDate.after(dateMinus24Hours))
                return 2;
            else if(messageDate.after(dateMinus7days))
                return 1;
            else
                return 0;

        } catch (Exception e) {
            System.out.println("Erreur de parsing : " + e.getMessage());
        }
        return 0;
    }
}
