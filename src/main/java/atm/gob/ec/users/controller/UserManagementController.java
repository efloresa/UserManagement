package atm.gob.ec.users.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import atm.gob.ec.users.model.AmUsuariosSistema;
import atm.gob.ec.users.model.ClPersonas;
import atm.gob.ec.users.model.ConsultaDatosUsuario;
import atm.gob.ec.users.model.Vehiculo;
import atm.gob.ec.users.service.UserManagementServiceImp;

@RestController
//@CrossOrigin(origins="http://localhost:8080")
@RequestMapping(value="/trx")
public class UserManagementController {
	
	@Autowired
	private UserManagementServiceImp usermngmntService;
	
//	@Autowired
//	private ConsultaVehiculoServiceImp consultavehService;
	  
	@GetMapping("users/consulta/usuarioSistema/{id_usuario}")
	//@RequestMapping(value = "users/{id_usuario}", produces = MediaType.APPLICATION_JSON_VALUE)
	public List<AmUsuariosSistema> getUserByID(@PathVariable("id_usuario") String id_usuario, AmUsuariosSistema usuario){
		usuario.setID_USUARIO(id_usuario.toUpperCase());
		return usermngmntService.getUsuarioByID(usuario);			
	}
	
	@GetMapping("users/consulta/usuarioSistemaList")
	//@RequestMapping(value = "users-list", produces = MediaType.APPLICATION_JSON_VALUE)
	public List<AmUsuariosSistema> getAllUsers() {
		return usermngmntService.getAllUsers();
	}
		
	@GetMapping("persons/consulta/clPersonas/{identificacion}")
	public List<ClPersonas> getUserByID(@PathVariable("identificacion") String identificacion, ClPersonas persona){
		persona.setIdentificacion(identificacion);
		return usermngmntService.getPersonaByID(persona);			
	}
		
	@GetMapping("users/consulta/consultaUsuario/{id_usuario}")
	//@RequestMapping(value = "rpt/users/{id_usuario}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ConsultaDatosUsuario getDatosUsuario(@PathVariable("id_usuario") String id_usuario){
		return usermngmntService.getDatosUsuario(id_usuario.toUpperCase());
	}
	
	@GetMapping("vehiculos/consulta/consultaVehiculo/{ps_placa}")
	//@RequestMapping(value = "/vehiculos/consulta/consultaVehiculo/{ps_placa}" , method = RequestMethod.GET)
	public Vehiculo consultaPlaca(@PathVariable("ps_placa") String ps_placa){
		return usermngmntService.consultaVehiculo(ps_placa.toUpperCase());	
	}
	
}
