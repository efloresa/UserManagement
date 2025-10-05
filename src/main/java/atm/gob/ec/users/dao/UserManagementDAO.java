package atm.gob.ec.users.dao;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;
import org.hibernate.type.LongType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.stereotype.Repository;

import atm.gob.ec.users.model.AmUsuariosSistema;
import atm.gob.ec.users.model.ClPersonas;
import atm.gob.ec.users.model.ConsultaDatosUsuario;
import atm.gob.ec.users.model.Vehiculo;

@Repository
public class UserManagementDAO implements UserManagementDAOImp {

	@Autowired
	private SessionFactory sessionFactory;
	
	@PersistenceContext
	private EntityManager entityManager;
	
	private String sql;
	
	Session currentSession;
	
	@Override
//	public List<AmUsuariosSistema> getUsuarioByID(String id_usuario) {
	public List<AmUsuariosSistema> getUsuarioByID(AmUsuariosSistema usuario) {
		sql = "SELECT u from AmUsuariosSistema u where u.ID_USUARIO = :a1";
		currentSession = sessionFactory.getCurrentSession();
		Query<AmUsuariosSistema> query = currentSession.createQuery(sql, AmUsuariosSistema.class);
		query.setParameter("a1", usuario.getID_USUARIO());
		List<AmUsuariosSistema> list=query.getResultList();
		return list;
	}

	@Override
	public List<AmUsuariosSistema> getAllUsers() {
		// TODO Auto-generated method stub
		sql = "SELECT u from AmUsuariosSistema u";
		currentSession = sessionFactory.getCurrentSession();
		Query<AmUsuariosSistema> query = currentSession.createQuery(sql, AmUsuariosSistema.class);
		List<AmUsuariosSistema> list=query.getResultList();
		return list;
	}
	
	@Procedure
	public List<AmUsuariosSistema> autenticador(){
		return null;
	}

	@Override
	public List<ClPersonas> getPersonaByID(ClPersonas persona) {
		// TODO Auto-generated method stub
		sql = "SELECT u from ClPersonas u where u.identificacion = :a1";
		currentSession = sessionFactory.getCurrentSession();
		Query<ClPersonas> query = currentSession.createQuery(sql, ClPersonas.class);
		query.setParameter("a1", persona.getIdentificacion());
		List<ClPersonas> list=query.getResultList();
		return list;
	}

	@Override
	public List<ClPersonas> getAllPersonas() {
		// TODO Auto-generated method stub
		sql = "SELECT u from ClPersonas u";
		currentSession = sessionFactory.getCurrentSession();
		Query<ClPersonas> query = currentSession.createQuery(sql, ClPersonas.class);
		List<ClPersonas> list=query.getResultList();
		return list;
	}
	
	@Override
	public ConsultaDatosUsuario getDatosUsuario(String id_usuario) {
		
		Object[] obj = new Object[11];
		List<ConsultaDatosUsuario> list ;
		Query<ConsultaDatosUsuario> query;
		
		ConsultaDatosUsuario dus = new ConsultaDatosUsuario();
				
		sql =   "SELECT "
				+ "B.ID_IDENTIFICACION id_identificacion, "
				+ "B.IDENTIFICACION identificacion, "
				+ "A.DESCRIPCION nombre_completo, "
				+ "A.ID_USUARIO id_usuario, "
				+ "A.CORREO correo_e, "
				//+ "TO_CHAR(A.FECHA_ULTIMA_CONEXION, 'dd/mm/yyyy') fecha_ultima_conexion, "
				//+ "NVL((SELECT TO_CHAR(cast(MAX(d.timestamp) AS DATE), 'dd/mm/yyyy hh24:mi:ss') FROM DBA_AUDIT_SESSION d WHERE d.username = a.id_usuario), TO_CHAR(A.FECHA_ULTIMA_CONEXION, 'dd/mm/yyyy hh24:mi:ss')) FECHA_ULTIMA_CONEXION, "
				//+ "(SELECT TO_CHAR(AUE.DESDE, 'dd/mm/yyyy') FROM AM_USUARIOS_EMPRESAS AUE WHERE AUE.ID_USUARIO = A.ID_USUARIO) fecha_creacion, "
				+ "A.ESTADO estado_sistema, "
				+ "(SELECT DBU.ACCOUNT_STATUS FROM DBA_USERS DBU WHERE DBU.USERNAME = A.ID_USUARIO) estado_bd, "
				+ "(SELECT O.ID_OFICINA FROM AM_USUARIOS_EMPRESAS O WHERE O.ID_USUARIO = A.ID_USUARIO) id_oficina, "
				+ "SUBSTR(DBMS_OBFUSCATION_TOOLKIT.DESDECRYPT(INPUT_STRING => A.CLAVE, KEY_STRING => 'YOVERISA'), 1, (INSTR(DBMS_OBFUSCATION_TOOLKIT.DESDECRYPT(INPUT_STRING => A.CLAVE, KEY_STRING => 'YOVERISA'), '*', 1) - 1)) pwd "
				+ "FROM AM_USUARIOS_SISTEMA A, CL_PERSONAS B "
				+ "WHERE A.ID_PERSONA = B.ID_PERSONA "
				+ "AND A.ID_USUARIO = :a1 ";
		
		currentSession = sessionFactory.getCurrentSession();		
		
		try {
			
			//query = currentSession.createSQLQuery(sql).setParameter("a1", id_usuario);
			//List<DatosUsuario> list= query.getResultList();
			
			list = currentSession.createSQLQuery(sql).setParameter("a1", id_usuario).getResultList();
			//DatosUsuario dus = (DatosUsuario)currentSession.createSQLQuery(sql).addScalar("id_persona", LongType.INSTANCE).setParameter("a1", id_usuario).getSingleResult();
			//DatosUsuario dus = (DatosUsuario) currentSession.createSQLQuery(sql).setParameter("a1", id_usuario).getSingleResult();
			
			obj = (Object[]) currentSession.createSQLQuery(sql).setParameter("a1", id_usuario).getSingleResult(); 
			
		}catch(NoResultException e) {
			e.printStackTrace();
		}
		
		//for(int i = 0; i < obj.length; i++)
		//	System.out.println(obj[i]);		
		
		//dus.setId_persona((Long) obj[0]);
		dus.setId_identificacion((String) obj[0]);
		dus.setIdentificacion((String) obj[1]);
		dus.setNombre_completo((String) obj[2]);
		dus.setId_usuario((String) obj[3]);
		dus.setCorreo_e((String) obj[4]);
		//dus.setFecha_ultima_conexion((String) obj[5]);
		//dus.setFecha_ultima_conexion((String) Timestamp.valueOf(obj[5]));
		//dus.setFecha_creacion((String) obj[6]);
		dus.setEstado_sistema((String) obj[5]);
		dus.setEstado_bd((String) obj[6]);
		dus.setId_oficina((String) obj[7]);
		dus.setPwd((String) obj[8]);		
		
		return dus;
		
	}

	@Override
	public Vehiculo consultaVehiculo(String psPlaca) {
		
		currentSession = sessionFactory.getCurrentSession();
		StoredProcedureQuery storedProcedureQuery = currentSession.createStoredProcedureQuery("isk_api_wsdatos.isp_datos_vehiculo");
		
		storedProcedureQuery.registerStoredProcedureParameter("pv_placa", String.class, ParameterMode.IN);
		storedProcedureQuery.registerStoredProcedureParameter("pv_clase_servicio", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_propietario", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_codmatricula", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_aniomatricula", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_estado", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_marca", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_modelo", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_tipo_vehiculo", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_clase", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_color", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_anio", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_capacidad", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_motor", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_chasis", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_restricciones", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_tiposervicio", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_infracciones", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_retenido", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_lugar_retenido", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_fecha_retencion", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_cooperativa", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_ruc_cooperativa", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_disco", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_tipoident", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_cedpropietario", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_fecha_matricula", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_fecha_caducidad", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_apellido1", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_apellido2", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_carroceria", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_cilindraje", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_tonelaje", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_combustible", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_pais", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_numejes", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_contrato", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_infraestructura", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_idalterno", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_tipo_transporte", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_num_ruedas", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_coderror", String.class, ParameterMode.OUT);
		storedProcedureQuery.registerStoredProcedureParameter("pv_mensaje", String.class, ParameterMode.OUT);
		
		storedProcedureQuery.setParameter("pv_placa", psPlaca);
		storedProcedureQuery.execute();
		
		Vehiculo vehiculo = new Vehiculo();

		vehiculo.setClaseServicio((String)storedProcedureQuery.getOutputParameterValue("pv_clase_servicio"));
		vehiculo.setPropietario((String)storedProcedureQuery.getOutputParameterValue("pv_propietario"));
		vehiculo.setCodigoMatricula((String)storedProcedureQuery.getOutputParameterValue("pv_codmatricula"));
		vehiculo.setAnioMatricula((String)storedProcedureQuery.getOutputParameterValue("pv_aniomatricula"));
		vehiculo.setEstado((String)storedProcedureQuery.getOutputParameterValue("pv_estado"));
		vehiculo.setMarca((String)storedProcedureQuery.getOutputParameterValue("pv_marca"));
		vehiculo.setModelo((String)storedProcedureQuery.getOutputParameterValue("pv_modelo"));
		vehiculo.setTipoVehiculo((String)storedProcedureQuery.getOutputParameterValue("pv_tipo_vehiculo"));
		vehiculo.setClase((String)storedProcedureQuery.getOutputParameterValue("pv_clase"));
		vehiculo.setColor((String)storedProcedureQuery.getOutputParameterValue("pv_color"));
		vehiculo.setAnio((String)storedProcedureQuery.getOutputParameterValue("pv_anio"));
		vehiculo.setCapacidad((String)storedProcedureQuery.getOutputParameterValue("pv_capacidad"));
		vehiculo.setMotor((String)storedProcedureQuery.getOutputParameterValue("pv_motor"));
		vehiculo.setChasis((String)storedProcedureQuery.getOutputParameterValue("pv_chasis"));
		vehiculo.setRestricciones((String)storedProcedureQuery.getOutputParameterValue("pv_restricciones"));
		vehiculo.setTipoServicio((String)storedProcedureQuery.getOutputParameterValue("pv_tiposervicio"));
		vehiculo.setInfracciones((String)storedProcedureQuery.getOutputParameterValue("pv_infracciones"));
		vehiculo.setRetenido((String)storedProcedureQuery.getOutputParameterValue("pv_retenido"));
		vehiculo.setLugarRetenido((String)storedProcedureQuery.getOutputParameterValue("pv_lugar_retenido"));
		vehiculo.setFechaRetencion((String)storedProcedureQuery.getOutputParameterValue("pv_fecha_retencion"));
		vehiculo.setCooperativa((String)storedProcedureQuery.getOutputParameterValue("pv_cooperativa"));
		vehiculo.setRucCooperativa((String) storedProcedureQuery.getOutputParameterValue("pv_ruc_cooperativa"));
		vehiculo.setDisco((String) storedProcedureQuery.getOutputParameterValue("pv_disco"));
		vehiculo.setTipoIdentificacion((String) storedProcedureQuery.getOutputParameterValue("pv_tipoident"));
		vehiculo.setCedulaPropietario((String) storedProcedureQuery.getOutputParameterValue("pv_cedpropietario"));
		vehiculo.setFechaMatricula((String) storedProcedureQuery.getOutputParameterValue("pv_fecha_matricula"));
		vehiculo.setFechaCcaducidad((String)storedProcedureQuery.getOutputParameterValue("pv_fecha_caducidad"));
		vehiculo.setApellido1((String)storedProcedureQuery.getOutputParameterValue("pv_apellido1"));
		vehiculo.setApellido2((String)storedProcedureQuery.getOutputParameterValue("pv_apellido2"));
		vehiculo.setCarroceria((String)storedProcedureQuery.getOutputParameterValue("pv_carroceria"));
		vehiculo.setCilindraje((String)storedProcedureQuery.getOutputParameterValue("pv_cilindraje"));
		vehiculo.setTonelaje((String)storedProcedureQuery.getOutputParameterValue("pv_tonelaje"));
		vehiculo.setCombustible((String)storedProcedureQuery.getOutputParameterValue("pv_combustible"));
		vehiculo.setPais((String)storedProcedureQuery.getOutputParameterValue("pv_pais"));
		vehiculo.setNumejes((String)storedProcedureQuery.getOutputParameterValue("pv_numejes"));
		vehiculo.setContrato((String)storedProcedureQuery.getOutputParameterValue("pv_contrato"));
		vehiculo.setInfraestructura((String)storedProcedureQuery.getOutputParameterValue("pv_infraestructura"));
		vehiculo.setIdalterno((String)storedProcedureQuery.getOutputParameterValue("pv_idalterno"));
		vehiculo.setTipoTransporte((String)storedProcedureQuery.getOutputParameterValue("pv_tipo_transporte"));
		vehiculo.setNumeroRuedas((String)storedProcedureQuery.getOutputParameterValue("pv_num_ruedas"));
		vehiculo.setCodigoError((String)storedProcedureQuery.getOutputParameterValue("pv_coderror"));
		vehiculo.setMensaje((String)storedProcedureQuery.getOutputParameterValue("pv_mensaje"));
		vehiculo.setPlaca(psPlaca);
		
		return vehiculo;
	}

}
