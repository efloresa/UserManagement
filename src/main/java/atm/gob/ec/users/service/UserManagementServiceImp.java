package atm.gob.ec.users.service;

import java.util.List;

import atm.gob.ec.users.model.AmUsuariosSistema;
import atm.gob.ec.users.model.ClPersonas;
import atm.gob.ec.users.model.ConsultaDatosUsuario;
import atm.gob.ec.users.model.Vehiculo;

public interface UserManagementServiceImp {
	
	public List<AmUsuariosSistema> getUsuarioByID(AmUsuariosSistema usuario);
	
	public List<AmUsuariosSistema> getAllUsers();

	public List<ClPersonas> getPersonaByID(ClPersonas persona);
	
	public List<ClPersonas> getAllPersonas();
	
	ConsultaDatosUsuario getDatosUsuario(String id_usuario);

	Vehiculo consultaVehiculo(String placa);
	
}

