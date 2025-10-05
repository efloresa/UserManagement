package atm.gob.ec.users.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="AM_USUARIOS_SISTEMA")
public class AmUsuariosSistema {
	
	public AmUsuariosSistema() {
		
	}
	
    @Id
    @Column(name="ID_USUARIO")
    private String ID_USUARIO;

    @Column(name="DESCRIPCION")
    private String DESCRIPCION;
    
    @Column(name="ID_EMPRESA_POR_DEFECTO")
    private String ID_EMPRESA_POR_DEFECTO;
    
    @Column(name="ID_IMPRESORA")
    private String ID_IMPRESORA;
    
    @Column(name="SEGURIDAD")
    private Long SEGURIDAD;
    
    @Column(name="FECHA_ULTIMO_CAMBIO")
    private Date FECHA_ULTIMO_CAMBIO;
    
    @Column(name="TERMINAL_ULTIMO_CAMBIO")
    private String TERMINAL_ULTIMO_CAMBIO;
    
    @Column(name="POLITICA_CAMBIO")
    private String POLITICA_CAMBIO;
    
    @Column(name="OBLIGATORIO_1RA_VEZ")
    private String OBLIGATORIO_1RA_VEZ;
    
    @Column(name="FECHA_ULTIMA_CONEXION")
    private Date FECHA_ULTIMA_CONEXION;
    
    @Column(name="ESTADO")
    private String ESTADO;
    
    @Column(name="NUMERO_DIAS")
    private Long NUMERO_DIAS;
    
    @Column(name="CLAVE")
    private String CLAVE;
    
    @Column(name="ID_PERSONA")
    private Long ID_PERSONA;
    
    @Column(name="MODO_CONEXION")
    private String MODO_CONEXION;
    
    @Column(name="CORREO")
    private String CORREO;
    
    @Column(name="TIPO_USUARIO")
    private String TIPO_USUARIO;
    
    @Column(name="DOMINIO")
    private String DOMINIO;
    
    @Column(name="TIEMPO_INACTIVIDAD")
    private Long TIEMPO_INACTIVIDAD;
    
    @Column(name="ACCION_INTENTOS_LOGIN")
    private String ACCION_INTENTOS_LOGIN;
    
    @Column(name="AUDIT_USUARIO_INGRESO")
    private String AUDIT_USUARIO_INGRESO;
    
    @Column(name="AUDIT_USUARIO_MODIFICACION")
    private String AUDIT_USUARIO_MODIFICACION;
    
    @Column(name="AUDIT_TERMINAL_INGRESO")
    private String AUDIT_TERMINAL_INGRESO;
    
    @Column(name="AUDIT_TERMINAL_MODIFICACION")
    private String AUDIT_TERMINAL_MODIFICACION;
    
    @Column(name="AUDIT_FECHA_INGRESO")
    private Date AUDIT_FECHA_INGRESO;
    
    @Column(name="AUDIT_FECHA_MODIFICACION")
    private Date AUDIT_FECHA_MODIFICACION;
    
    @Column(name="AUDIT_SERVIDOR_INGRESO")
    private String AUDIT_SERVIDOR_INGRESO;
    
    @Column(name="AUDIT_SERVIDOR_MODIFICACION")
    private String AUDIT_SERVIDOR_MODIFICACION;

	@Override
	public String toString() {
		return "AmUsuariosSistema [ID_USUARIO=" + ID_USUARIO + ", DESCRIPCION=" + DESCRIPCION
				+ ", ID_EMPRESA_POR_DEFECTO=" + ID_EMPRESA_POR_DEFECTO + ", ID_IMPRESORA=" + ID_IMPRESORA
				+ ", SEGURIDAD=" + SEGURIDAD + ", FECHA_ULTIMO_CAMBIO=" + FECHA_ULTIMO_CAMBIO
				+ ", TERMINAL_ULTIMO_CAMBIO=" + TERMINAL_ULTIMO_CAMBIO + ", POLITICA_CAMBIO=" + POLITICA_CAMBIO
				+ ", OBLIGATORIO_1RA_VEZ=" + OBLIGATORIO_1RA_VEZ + ", FECHA_ULTIMA_CONEXION=" + FECHA_ULTIMA_CONEXION
				+ ", ESTADO=" + ESTADO + ", NUMERO_DIAS=" + NUMERO_DIAS + ", CLAVE=" + CLAVE + ", ID_PERSONA="
				+ ID_PERSONA + ", MODO_CONEXION=" + MODO_CONEXION + ", CORREO=" + CORREO + ", TIPO_USUARIO="
				+ TIPO_USUARIO + ", DOMINIO=" + DOMINIO + ", TIEMPO_INACTIVIDAD=" + TIEMPO_INACTIVIDAD
				+ ", ACCION_INTENTOS_LOGIN=" + ACCION_INTENTOS_LOGIN + ", AUDIT_USUARIO_INGRESO="
				+ AUDIT_USUARIO_INGRESO + ", AUDIT_USUARIO_MODIFICACION=" + AUDIT_USUARIO_MODIFICACION
				+ ", AUDIT_TERMINAL_INGRESO=" + AUDIT_TERMINAL_INGRESO + ", AUDIT_TERMINAL_MODIFICACION="
				+ AUDIT_TERMINAL_MODIFICACION + ", AUDIT_FECHA_INGRESO=" + AUDIT_FECHA_INGRESO
				+ ", AUDIT_FECHA_MODIFICACION=" + AUDIT_FECHA_MODIFICACION + ", AUDIT_SERVIDOR_INGRESO="
				+ AUDIT_SERVIDOR_INGRESO + ", AUDIT_SERVIDOR_MODIFICACION=" + AUDIT_SERVIDOR_MODIFICACION + "]";
	}

	public String getID_USUARIO() {
		return ID_USUARIO;
	}

	public void setID_USUARIO(String iD_USUARIO) {
		ID_USUARIO = iD_USUARIO;
	}

	public String getDESCRIPCION() {
		return DESCRIPCION;
	}

	public void setDESCRIPCION(String dESCRIPCION) {
		DESCRIPCION = dESCRIPCION;
	}

	public String getID_EMPRESA_POR_DEFECTO() {
		return ID_EMPRESA_POR_DEFECTO;
	}

	public void setID_EMPRESA_POR_DEFECTO(String iD_EMPRESA_POR_DEFECTO) {
		ID_EMPRESA_POR_DEFECTO = iD_EMPRESA_POR_DEFECTO;
	}

	public String getID_IMPRESORA() {
		return ID_IMPRESORA;
	}

	public void setID_IMPRESORA(String iD_IMPRESORA) {
		ID_IMPRESORA = iD_IMPRESORA;
	}

	public Long getSEGURIDAD() {
		return SEGURIDAD;
	}

	public void setSEGURIDAD(Long sEGURIDAD) {
		SEGURIDAD = sEGURIDAD;
	}

	public Date getFECHA_ULTIMO_CAMBIO() {
		return FECHA_ULTIMO_CAMBIO;
	}

	public void setFECHA_ULTIMO_CAMBIO(Date fECHA_ULTIMO_CAMBIO) {
		FECHA_ULTIMO_CAMBIO = fECHA_ULTIMO_CAMBIO;
	}

	public String getTERMINAL_ULTIMO_CAMBIO() {
		return TERMINAL_ULTIMO_CAMBIO;
	}

	public void setTERMINAL_ULTIMO_CAMBIO(String tERMINAL_ULTIMO_CAMBIO) {
		TERMINAL_ULTIMO_CAMBIO = tERMINAL_ULTIMO_CAMBIO;
	}

	public String getPOLITICA_CAMBIO() {
		return POLITICA_CAMBIO;
	}

	public void setPOLITICA_CAMBIO(String pOLITICA_CAMBIO) {
		POLITICA_CAMBIO = pOLITICA_CAMBIO;
	}

	public String getOBLIGATORIO_1RA_VEZ() {
		return OBLIGATORIO_1RA_VEZ;
	}

	public void setOBLIGATORIO_1RA_VEZ(String oBLIGATORIO_1RA_VEZ) {
		OBLIGATORIO_1RA_VEZ = oBLIGATORIO_1RA_VEZ;
	}

	public Date getFECHA_ULTIMA_CONEXION() {
		return FECHA_ULTIMA_CONEXION;
	}

	public void setFECHA_ULTIMA_CONEXION(Date fECHA_ULTIMA_CONEXION) {
		FECHA_ULTIMA_CONEXION = fECHA_ULTIMA_CONEXION;
	}

	public String getESTADO() {
		return ESTADO;
	}

	public void setESTADO(String eSTADO) {
		ESTADO = eSTADO;
	}

	public Long getNUMERO_DIAS() {
		return NUMERO_DIAS;
	}

	public void setNUMERO_DIAS(Long nUMERO_DIAS) {
		NUMERO_DIAS = nUMERO_DIAS;
	}

	public String getCLAVE() {
		return CLAVE;
	}

	public void setCLAVE(String cLAVE) {
		CLAVE = cLAVE;
	}

	public Long getID_PERSONA() {
		return ID_PERSONA;
	}

	public void setID_PERSONA(Long iD_PERSONA) {
		ID_PERSONA = iD_PERSONA;
	}

	public String getMODO_CONEXION() {
		return MODO_CONEXION;
	}

	public void setMODO_CONEXION(String mODO_CONEXION) {
		MODO_CONEXION = mODO_CONEXION;
	}

	public String getCORREO() {
		return CORREO;
	}

	public void setCORREO(String cORREO) {
		CORREO = cORREO;
	}

	public String getTIPO_USUARIO() {
		return TIPO_USUARIO;
	}

	public void setTIPO_USUARIO(String tIPO_USUARIO) {
		TIPO_USUARIO = tIPO_USUARIO;
	}

	public String getDOMINIO() {
		return DOMINIO;
	}

	public void setDOMINIO(String dOMINIO) {
		DOMINIO = dOMINIO;
	}

	public Long getTIEMPO_INACTIVIDAD() {
		return TIEMPO_INACTIVIDAD;
	}

	public void setTIEMPO_INACTIVIDAD(Long tIEMPO_INACTIVIDAD) {
		TIEMPO_INACTIVIDAD = tIEMPO_INACTIVIDAD;
	}

	public String getACCION_INTENTOS_LOGIN() {
		return ACCION_INTENTOS_LOGIN;
	}

	public void setACCION_INTENTOS_LOGIN(String aCCION_INTENTOS_LOGIN) {
		ACCION_INTENTOS_LOGIN = aCCION_INTENTOS_LOGIN;
	}

	public String getAUDIT_USUARIO_INGRESO() {
		return AUDIT_USUARIO_INGRESO;
	}

	public void setAUDIT_USUARIO_INGRESO(String aUDIT_USUARIO_INGRESO) {
		AUDIT_USUARIO_INGRESO = aUDIT_USUARIO_INGRESO;
	}

	public String getAUDIT_USUARIO_MODIFICACION() {
		return AUDIT_USUARIO_MODIFICACION;
	}

	public void setAUDIT_USUARIO_MODIFICACION(String aUDIT_USUARIO_MODIFICACION) {
		AUDIT_USUARIO_MODIFICACION = aUDIT_USUARIO_MODIFICACION;
	}

	public String getAUDIT_TERMINAL_INGRESO() {
		return AUDIT_TERMINAL_INGRESO;
	}

	public void setAUDIT_TERMINAL_INGRESO(String aUDIT_TERMINAL_INGRESO) {
		AUDIT_TERMINAL_INGRESO = aUDIT_TERMINAL_INGRESO;
	}

	public String getAUDIT_TERMINAL_MODIFICACION() {
		return AUDIT_TERMINAL_MODIFICACION;
	}

	public void setAUDIT_TERMINAL_MODIFICACION(String aUDIT_TERMINAL_MODIFICACION) {
		AUDIT_TERMINAL_MODIFICACION = aUDIT_TERMINAL_MODIFICACION;
	}

	public Date getAUDIT_FECHA_INGRESO() {
		return AUDIT_FECHA_INGRESO;
	}

	public void setAUDIT_FECHA_INGRESO(Date aUDIT_FECHA_INGRESO) {
		AUDIT_FECHA_INGRESO = aUDIT_FECHA_INGRESO;
	}

	public Date getAUDIT_FECHA_MODIFICACION() {
		return AUDIT_FECHA_MODIFICACION;
	}

	public void setAUDIT_FECHA_MODIFICACION(Date aUDIT_FECHA_MODIFICACION) {
		AUDIT_FECHA_MODIFICACION = aUDIT_FECHA_MODIFICACION;
	}

	public String getAUDIT_SERVIDOR_INGRESO() {
		return AUDIT_SERVIDOR_INGRESO;
	}

	public void setAUDIT_SERVIDOR_INGRESO(String aUDIT_SERVIDOR_INGRESO) {
		AUDIT_SERVIDOR_INGRESO = aUDIT_SERVIDOR_INGRESO;
	}

	public String getAUDIT_SERVIDOR_MODIFICACION() {
		return AUDIT_SERVIDOR_MODIFICACION;
	}

	public void setAUDIT_SERVIDOR_MODIFICACION(String aUDIT_SERVIDOR_MODIFICACION) {
		AUDIT_SERVIDOR_MODIFICACION = aUDIT_SERVIDOR_MODIFICACION;
	} 
    
    

}
