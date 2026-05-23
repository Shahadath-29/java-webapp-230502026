package com.codegnan.app.javawebapp23052026.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "employee_credentials")
public class Credentials {
	@Id
	@Column(name = "credentials_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int credentialsId;
	@Column(name = "username")
	private String username;
	@Column(name = "password")
	private String password;

	public Credentials() {
	}

	public Credentials(int credentialsId, String username, String password) {
		this.credentialsId = credentialsId;
		this.username = username;
		this.password = password;
	}

	public int getCredentialsId() {
		return credentialsId;
	}

	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}

	public void setCredentialsId(int credentialsId) {
		this.credentialsId = credentialsId;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Credentials [credentialsId=" + credentialsId + ", username=" + username + ", password=" + password
				+ "]";
	}
}