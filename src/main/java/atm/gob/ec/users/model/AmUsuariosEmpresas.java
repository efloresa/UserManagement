package atm.gob.ec.users.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="AM_USUARIOS_EMPRESAS")
public class AmUsuariosEmpresas {
	
	@Id
	@Column(name="ID_USUARIO")
	private String id_usuario;
	
	@Column(name="ID_EMPRESA")
	private String id_empresa;
	
	@Column(name="HASTA")
	private Date hasta;
	
	@Column(name="DESDE")
	private Date desde;
	
	@Column(name="ID_POS")
	private String id_pos;
	
	@Column(name="ID_TIPO_USR")
	private String id_tipo_usr;
	
	@Column(name="ID_AREA")
	private String id_area;
	
	@Column(name="ID_OFICINA")
	private String id_oficina;
	
	@Column(name="ID_EMPRESA_SUBALTERNO_DE")
	private String id_empresa_subalterno_de;
	
	@Column(name="ID_USUARIO_SUBALTERNO_DE")
	private String id_usuario_subalterno_de;
	
	@Column(name="CANTIDAD_TRAMITES")
	private Long cantidad_tramites;
	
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
		return "AmUsuariosEmpresas [id_usuario=" + id_usuario + ", id_empresa=" + id_empresa + ", hasta=" + hasta
				+ ", desde=" + desde + ", id_pos=" + id_pos + ", id_tipo_usr=" + id_tipo_usr + ", id_area=" + id_area
				+ ", id_oficina=" + id_oficina + ", id_empresa_subalterno_de=" + id_empresa_subalterno_de
				+ ", id_usuario_subalterno_de=" + id_usuario_subalterno_de + ", cantidad_tramites=" + cantidad_tramites
				+ ", audit_usuario_ingreso=" + audit_usuario_ingreso + ", audit_usuario_modificacion="
				+ audit_usuario_modificacion + ", audit_terminal_ingreso=" + audit_terminal_ingreso
				+ ", audit_terminal_modificacion=" + audit_terminal_modificacion + ", audit_fecha_ingreso="
				+ audit_fecha_ingreso + ", audit_fecha_modificacion=" + audit_fecha_modificacion
				+ ", audit_servidor_ingreso=" + audit_servidor_ingreso + ", audit_servidor_modificacion="
				+ audit_servidor_modificacion + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((audit_fecha_ingreso == null) ? 0 : audit_fecha_ingreso.hashCode());
		result = prime * result + ((audit_fecha_modificacion == null) ? 0 : audit_fecha_modificacion.hashCode());
		result = prime * result + ((audit_servidor_ingreso == null) ? 0 : audit_servidor_ingreso.hashCode());
		result = prime * result + ((audit_servidor_modificacion == null) ? 0 : audit_servidor_modificacion.hashCode());
		result = prime * result + ((audit_terminal_ingreso == null) ? 0 : audit_terminal_ingreso.hashCode());
		result = prime * result + ((audit_terminal_modificacion == null) ? 0 : audit_terminal_modificacion.hashCode());
		result = prime * result + ((audit_usuario_ingreso == null) ? 0 : audit_usuario_ingreso.hashCode());
		result = prime * result + ((audit_usuario_modificacion == null) ? 0 : audit_usuario_modificacion.hashCode());
		result = prime * result + ((cantidad_tramites == null) ? 0 : cantidad_tramites.hashCode());
		result = prime * result + ((desde == null) ? 0 : desde.hashCode());
		result = prime * result + ((hasta == null) ? 0 : hasta.hashCode());
		result = prime * result + ((id_area == null) ? 0 : id_area.hashCode());
		result = prime * result + ((id_empresa == null) ? 0 : id_empresa.hashCode());
		result = prime * result + ((id_empresa_subalterno_de == null) ? 0 : id_empresa_subalterno_de.hashCode());
		result = prime * result + ((id_oficina == null) ? 0 : id_oficina.hashCode());
		result = prime * result + ((id_pos == null) ? 0 : id_pos.hashCode());
		result = prime * result + ((id_tipo_usr == null) ? 0 : id_tipo_usr.hashCode());
		result = prime * result + ((id_usuario == null) ? 0 : id_usuario.hashCode());
		result = prime * result + ((id_usuario_subalterno_de == null) ? 0 : id_usuario_subalterno_de.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		AmUsuariosEmpresas other = (AmUsuariosEmpresas) obj;
		if (audit_fecha_ingreso == null) {
			if (other.audit_fecha_ingreso != null)
				return false;
		} else if (!audit_fecha_ingreso.equals(other.audit_fecha_ingreso))
			return false;
		if (audit_fecha_modificacion == null) {
			if (other.audit_fecha_modificacion != null)
				return false;
		} else if (!audit_fecha_modificacion.equals(other.audit_fecha_modificacion))
			return false;
		if (audit_servidor_ingreso == null) {
			if (other.audit_servidor_ingreso != null)
				return false;
		} else if (!audit_servidor_ingreso.equals(other.audit_servidor_ingreso))
			return false;
		if (audit_servidor_modificacion == null) {
			if (other.audit_servidor_modificacion != null)
				return false;
		} else if (!audit_servidor_modificacion.equals(other.audit_servidor_modificacion))
			return false;
		if (audit_terminal_ingreso == null) {
			if (other.audit_terminal_ingreso != null)
				return false;
		} else if (!audit_terminal_ingreso.equals(other.audit_terminal_ingreso))
			return false;
		if (audit_terminal_modificacion == null) {
			if (other.audit_terminal_modificacion != null)
				return false;
		} else if (!audit_terminal_modificacion.equals(other.audit_terminal_modificacion))
			return false;
		if (audit_usuario_ingreso == null) {
			if (other.audit_usuario_ingreso != null)
				return false;
		} else if (!audit_usuario_ingreso.equals(other.audit_usuario_ingreso))
			return false;
		if (audit_usuario_modificacion == null) {
			if (other.audit_usuario_modificacion != null)
				return false;
		} else if (!audit_usuario_modificacion.equals(other.audit_usuario_modificacion))
			return false;
		if (cantidad_tramites == null) {
			if (other.cantidad_tramites != null)
				return false;
		} else if (!cantidad_tramites.equals(other.cantidad_tramites))
			return false;
		if (desde == null) {
			if (other.desde != null)
				return false;
		} else if (!desde.equals(other.desde))
			return false;
		if (hasta == null) {
			if (other.hasta != null)
				return false;
		} else if (!hasta.equals(other.hasta))
			return false;
		if (id_area == null) {
			if (other.id_area != null)
				return false;
		} else if (!id_area.equals(other.id_area))
			return false;
		if (id_empresa == null) {
			if (other.id_empresa != null)
				return false;
		} else if (!id_empresa.equals(other.id_empresa))
			return false;
		if (id_empresa_subalterno_de == null) {
			if (other.id_empresa_subalterno_de != null)
				return false;
		} else if (!id_empresa_subalterno_de.equals(other.id_empresa_subalterno_de))
			return false;
		if (id_oficina == null) {
			if (other.id_oficina != null)
				return false;
		} else if (!id_oficina.equals(other.id_oficina))
			return false;
		if (id_pos == null) {
			if (other.id_pos != null)
				return false;
		} else if (!id_pos.equals(other.id_pos))
			return false;
		if (id_tipo_usr == null) {
			if (other.id_tipo_usr != null)
				return false;
		} else if (!id_tipo_usr.equals(other.id_tipo_usr))
			return false;
		if (id_usuario == null) {
			if (other.id_usuario != null)
				return false;
		} else if (!id_usuario.equals(other.id_usuario))
			return false;
		if (id_usuario_subalterno_de == null) {
			if (other.id_usuario_subalterno_de != null)
				return false;
		} else if (!id_usuario_subalterno_de.equals(other.id_usuario_subalterno_de))
			return false;
		return true;
	}

	public String getId_usuario() {
		return id_usuario;
	}

	public void setId_usuario(String id_usuario) {
		this.id_usuario = id_usuario;
	}

	public String getId_empresa() {
		return id_empresa;
	}

	public void setId_empresa(String id_empresa) {
		this.id_empresa = id_empresa;
	}

	public Date getHasta() {
		return hasta;
	}

	public void setHasta(Date hasta) {
		this.hasta = hasta;
	}

	public Date getDesde() {
		return desde;
	}

	public void setDesde(Date desde) {
		this.desde = desde;
	}

	public String getId_pos() {
		return id_pos;
	}

	public void setId_pos(String id_pos) {
		this.id_pos = id_pos;
	}

	public String getId_tipo_usr() {
		return id_tipo_usr;
	}

	public void setId_tipo_usr(String id_tipo_usr) {
		this.id_tipo_usr = id_tipo_usr;
	}

	public String getId_area() {
		return id_area;
	}

	public void setId_area(String id_area) {
		this.id_area = id_area;
	}

	public String getId_oficina() {
		return id_oficina;
	}

	public void setId_oficina(String id_oficina) {
		this.id_oficina = id_oficina;
	}

	public String getId_empresa_subalterno_de() {
		return id_empresa_subalterno_de;
	}

	public void setId_empresa_subalterno_de(String id_empresa_subalterno_de) {
		this.id_empresa_subalterno_de = id_empresa_subalterno_de;
	}

	public String getId_usuario_subalterno_de() {
		return id_usuario_subalterno_de;
	}

	public void setId_usuario_subalterno_de(String id_usuario_subalterno_de) {
		this.id_usuario_subalterno_de = id_usuario_subalterno_de;
	}

	public Long getCantidad_tramites() {
		return cantidad_tramites;
	}

	public void setCantidad_tramites(Long cantidad_tramites) {
		this.cantidad_tramites = cantidad_tramites;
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
