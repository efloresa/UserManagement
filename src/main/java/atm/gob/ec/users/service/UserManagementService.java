package atm.gob.ec.users.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import atm.gob.ec.users.dao.UserManagementDAO;
import atm.gob.ec.users.model.AmUsuariosSistema;
import atm.gob.ec.users.model.ClPersonas;
import atm.gob.ec.users.model.ConsultaDatosUsuario;
import atm.gob.ec.users.model.Vehiculo;

@Service
@Transactional
public class UserManagementService implements UserManagementServiceImp {

	@Autowired
	private UserManagementDAO usermngntDao;

	@Override
//	public List<AmUsuariosSistema> getUsuarioByID(String id_usuario) {
	public List<AmUsuariosSistema> getUsuarioByID(AmUsuariosSistema usuario) {
		// TODO Auto-generated method stub
		return usermngntDao.getUsuarioByID(usuario);
	}

	@Override
	public List<AmUsuariosSistema> getAllUsers() {
		// TODO Auto-generated method stub
		return usermngntDao.getAllUsers();
	}

	@Override
	public List<ClPersonas> getPersonaByID(ClPersonas persona) {
		// TODO Auto-generated method stub
		return usermngntDao.getPersonaByID(persona);
	}

	@Override
	public List<ClPersonas> getAllPersonas() {
		// TODO Auto-generated method stub
		return usermngntDao.getAllPersonas();
	}

	@Override
	public ConsultaDatosUsuario getDatosUsuario(String id_usuario) {
		// TODO Auto-generated method stub
		return usermngntDao.getDatosUsuario(id_usuario);
	}
	
	@Override
	public Vehiculo consultaVehiculo(String placa) {
		// TODO Auto-generated method stub
		return usermngntDao.consultaVehiculo(placa);

	}

}
