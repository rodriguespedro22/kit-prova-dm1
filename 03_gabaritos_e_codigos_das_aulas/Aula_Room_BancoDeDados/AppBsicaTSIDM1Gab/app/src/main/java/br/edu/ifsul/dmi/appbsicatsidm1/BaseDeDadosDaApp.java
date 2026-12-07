package br.edu.ifsul.dmi.appbsicatsidm1;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Convite.class}, version = 1, exportSchema = false)
public abstract class BaseDeDadosDaApp extends RoomDatabase {
    public abstract ConviteDAO conviteDao();
}