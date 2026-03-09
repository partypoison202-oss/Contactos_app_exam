import androidx.room.*
import com.example.contactos_app.data.Contacto
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactoDao {
    // Obtenemos todos los contactos ordenados por nombre
    @Query("SELECT * FROM contactos ORDER BY nombre ASC")
    fun getAllContactos(): Flow<List<Contacto>>

    // Insertar contacto (si hay conflicto de ID, lo reemplaza)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContacto(contacto: Contacto)

    @Update
    suspend fun updateContacto(contacto: Contacto)

    @Delete
    suspend fun deleteContacto(contacto: Contacto)

    // Para obtener un contacto específico por ID (útil para la pantalla de detalle)
    @Query("SELECT * FROM contactos WHERE id = :id")
    suspend fun getContactoById(id: Int): Contacto?
}