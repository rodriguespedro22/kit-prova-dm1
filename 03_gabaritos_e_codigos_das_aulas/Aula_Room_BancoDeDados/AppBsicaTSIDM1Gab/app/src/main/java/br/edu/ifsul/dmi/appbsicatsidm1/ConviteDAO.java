package br.edu.ifsul.dmi.appbsicatsidm1;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ConviteDAO {
    @Query("SELECT * FROM convite ORDER BY destinatario ASC ")
    List<Convite> listarTodos();

    @Query("SELECT * FROM convite WHERE destinatario LIKE :filtroNome")
    List<Convite> listarTodosPorNome(String filtroNome);

    @Query("SELECT * FROM convite WHERE id = :id")
    Convite buscarUm(int id);

    @Update
    void atualizar(Convite convite);

    @Insert
    long inserir(Convite convite);

    @Delete
    void excluir(Convite convite);

}
