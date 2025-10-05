package atm.gob.ec.users.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AM_USUARIO_ROLES")
public class AmUsuarioRoles {
	
	@Id
	@Column(name="ID_EMPRESA")
	private String id_empresa;

	@Column(name="ID_USUARIO")
	private String id_usuario;

	@Column(name="ID_ROL")
	private String id_rol;

	@Column(name="AUDIT_USUARIO_INGRESO")
	private String audit_usuario_ingreso;

	@Column(name="AUDIT_USUARIO_MODIFICACION")
	private String audit_usuario_modificacion;

	@Column(name="AUDIT_TERMINAL_INGRESO")
	private String audit_terminal_ingreso;

	@Column(name="AUDIT_TERMINAL_MODIFICACION")
	private String audit_terminal_modificacion;

	@Column(name="AUDIT_FECHA_INGRESO")
	private Date audit_fecha_ingreso;

	@Column(name="AUDIT_FECHA_MODIFICACION")
	private Date audit_fecha_modificacion;

	@Column(name="AUDIT_SERVIDOR_INGRESO")
	private String audit_servidor_ingreso;

	@Column(name="AUDIT_SERVIDOR_MODIFICACION")
	private String audit_servidor_modificacion;

	@Override
	public String toString() {
		return "AmUsuarioRoles [id_empresa=" + id_empresa + ", id_usuario=" + id_usuario + ", id_rol=" + id_rol
				+ ", audit_usuario_ingreso=" + audit_usuario_ingreso + ", audit_usuario_modificacion="
				+ audit_usuario_modificacion + ", audit_terminal_ingreso=" + audit_terminal_ingreso
				+ ", audit_terminal_modificacion=" + audit_terminal_modificacion + ", audit_fecha_ingreso="
				+ audit_fecha_ingreso + ", audit_fecha_modificacion=" + audit_fecha_modificacion
				+ ", audit_servidor_ingreso=" + audit_servidor_ingreso + ", audit_servidor_modificacion="
				+ audit_servidor_modificacion + "]";
	}

	public String getId_empresa() {
		return id_empresa;
	}

	public void setId_empresa(String id_empresa) {
		this.id_empresa = id_empresa;
	}

	public String getId_usuario() {
		return id_usuario;
	}

	public void setId_usuario(String id_usuario) {
		this.id_usuario = id_usuario;
	}

	public String getId_rol() {
		return id_rol;
	}

	public void setId_rol(String id_rol) {
		this.id_rol = id_rol;
	}

	public String getAudit_usuario_ingreso() {
		return audit_usuario_ingreso;
	}

	public void setAudit_usuario_ingreso(String audit_usuario_ingreso) {
		this.audit_usuario_ingreso = audit_usuario_ingreso;
	}

	public String getAudit_usuario_modificacion() {
		return audit_usuario_modificacion;
	}

	public void setAudit_usuario_modificacion(String audit_usuario_modificacion) {
		this.audit_usuario_modificacion = audit_usuario_modificacion;
	}

	public String getAudit_terminal_ingreso() {
		return audit_terminal_ingreso;
	}

	public void setAudit_terminal_ingreso(String audit_terminal_ingreso) {
		this.audit_terminal_ingreso = audit_terminal_ingreso;
	}

	public String getAudit_terminal_modificacion() {
		return audit_terminal_modificacion;
	}

	public void setAudit_terminal_modificacion(String audit_terminal_modificacion) {
		this.audit_terminal_modificacion = audit_terminal_modificacion;
	}

	public Date getAudit_fecha_ingreso() {
		return audit_fecha_ingreso;
	}

	public void setAudit_fecha_ingreso(Date audit_fecha_ingreso) {
		this.audit_fecha_ingreso = audit_fecha_ingreso;
	}

	public Date getAudit_fecha_modificacion() {
		return audit_fecha_modificacion;
	}

	public void setAudit_fecha_modificacion(Date audit_fecha_modificacion) {
		this.audit_fecha_modificacion = audit_fecha_modificacion;
	}

	public String getAudit_servidor_ingreso() {
		return audit_servidor_ingreso;
	}

	public void setAudit_servidor_ingreso(String audit_servidor_ingreso) {
		this.audit_servidor_ingreso = audit_servidor_ingreso;
	}

	public String getAudit_servidor_modificacion() {
		return audit_servidor_modificacion;
	}

	public void setAudit_servidor_modificacion(String audit_servidor_modificacion) {
		this.audit_servidor_modificacion = audit_servidor_modificacion;
	}
	
	
	
	
}
