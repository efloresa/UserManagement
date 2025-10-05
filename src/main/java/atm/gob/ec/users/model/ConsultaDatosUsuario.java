package atm.gob.ec.users.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class ConsultaDatosUsuario {
	
//	private Long id_persona;
	private String id_identificacion;
	private String identificacion;
	private String nombre_completo;
	private String id_usuario;
	private String correo_e;
	private String fecha_ultima_conexion;
	private String fecha_creacion;
	private String estado_sistema;
	private String estado_bd;
	private String id_oficina;
	private String pwd;
	
	/*
	public Long getId_persona() {
		return id_persona;
	}
	public void setId_persona(Long id_persona) {
		this.id_persona = id_persona;
	}
	*/
	public String getId_identificacion() {
		return id_identificacion;
	}
	public void setId_identificacion(String id_identificacion) {
		this.id_identificacion = id_identificacion;
	}
	public String getIdentificacion() {
		return identificacion;
	}
	public void setIdentificacion(String identificacion) {
		this.identificacion = identificacion;
	}
	public String getNombre_completo() {
		return nombre_completo;
	}
	public void setNombre_completo(String nombre_completo) {
		this.nombre_completo = nombre_completo;
	}
	public String getId_usuario() {
		return id_usuario;
	}
	public void setId_usuario(String id_usuario) {
		this.id_usuario = id_usuario;
	}
	public String getCorreo_e() {
		return correo_e;
	}
	public void setCorreo_e(String correo_e) {
		this.correo_e = correo_e;
	}
	public String getFecha_ultima_conexion() {
		return fecha_ultima_conexion;
	}
	public void setFecha_ultima_conexion(String fecha_ultima_conexion) {
		this.fecha_ultima_conexion = fecha_ultima_conexion;
	}
	public String getFecha_creacion() {
		return fecha_creacion;
	}
	public void setFecha_creacion(String fecha_creacion) {
		this.fecha_creacion = fecha_creacion;
	}
	public String getEstado_sistema() {
		return estado_sistema;
	}
	public void setEstado_sistema(String estado_sistema) {
		this.estado_sistema = estado_sistema;
	}
	public String getEstado_bd() {
		return estado_bd;
	}
	public void setEstado_bd(String estado_bd) {
		this.estado_bd = estado_bd;
	}
	public String getId_oficina() {
		return id_oficina;
	}
	public void setId_oficina(String id_oficina) {
		this.id_oficina = id_oficina;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	
	@Override
	public String toString() {
		return "VVerificaUsuario [id_identificacion=" + id_identificacion + ", identificacion=" + identificacion
				+ ", nombre_completo=" + nombre_completo + ", id_usuario=" + id_usuario + ", correo_e=" + correo_e
				+ ", fecha_ultima_conexion=" + fecha_ultima_conexion + ", fecha_creacion=" + fecha_creacion
//				+ ", id_persona=" + id_persona 
				+ ", estado_sistema=" + estado_sistema + ", estado_bd=" + estado_bd
				+ ", id_oficina=" + id_oficina + ", pwd=" + pwd + "]";
	}
	
	
	
}
