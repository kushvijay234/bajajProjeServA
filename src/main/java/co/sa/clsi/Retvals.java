package co.sa.clsi;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "retvals")
public class Retvals {

	@Id
	private int id;
	private String valsent;
	private String sname;

	public Retvals() {
	}

	public Retvals(int id, String valsent, String sname) {
		super();
		this.id = id;
		this.valsent = valsent;
		this.sname = sname;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getValsent() {
		return valsent;
	}

	public void setValsent(String valsent) {
		this.valsent = valsent;
	}
	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	@Override
	public String toString() {
		return "Retvals [id=" + id + ", valsent=" + valsent + ", sname=" + sname + "]";
	}

}
