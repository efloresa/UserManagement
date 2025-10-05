package atm.gob.ec.users.dao;

import java.util.List;

import atm.gob.ec.users.model.AmUsuariosSistema;
import atm.gob.ec.users.model.ClPersonas;
import atm.gob.ec.users.model.ConsultaDatosUsuario;
import atm.gob.ec.users.model.Vehiculo;

//    public interface AmUsuariosSistemaDAOImp extends JpaRepository<AmUsuariosSistema, String> {
public interface UserManagementDAOImp {
	
    public List<AmUsuariosSistema> getUsuarioByID(AmUsuariosSistema usuario);
    
    public List<AmUsuariosSistema> getAllUsers();

	public List<ClPersonas> getPersonaByID(ClPersonas persona);
	
	public List<ClPersonas> getAllPersonas();
	
	public ConsultaDatosUsuario getDatosUsuario(String id_usuario);

    public Vehiculo consultaVehiculo(String psPlaca);
	
}
