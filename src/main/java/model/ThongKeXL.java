package model;

public class ThongKeXL {
	private String XuatSac, Tot, Kha, TrungBinh, Yeu, CanhBao;

	public ThongKeXL(String xuatSac, String tot, String kha, String trungBinh, String yeu, String canhBao) {
		super();
		XuatSac = xuatSac;
		Tot = tot;
		Kha = kha;
		TrungBinh = trungBinh;
		Yeu = yeu;
		CanhBao = canhBao;
	}

	public String getXuatSac() {
		return XuatSac;
	}

	public void setXuatSac(String xuatSac) {
		XuatSac = xuatSac;
	}

	public String getTot() {
		return Tot;
	}

	public void setTot(String tot) {
		Tot = tot;
	}

	public String getKha() {
		return Kha;
	}

	public void setKha(String kha) {
		Kha = kha;
	}

	public String getTrungBinh() {
		return TrungBinh;
	}

	public void setTrungBinh(String trungBinh) {
		TrungBinh = trungBinh;
	}

	public String getYeu() {
		return Yeu;
	}

	public void setYeu(String yeu) {
		Yeu = yeu;
	}

	public String getCanhBao() {
		return CanhBao;
	}

	public void setCanhBao(String canhBao) {
		CanhBao = canhBao;
	}

	@Override
	public String toString() {
		return "ThongKeXL [XuatSac=" + XuatSac + ", Tot=" + Tot + ", Kha=" + Kha + ", TrungBinh=" + TrungBinh + ", Yeu="
				+ Yeu + ", CanhBao=" + CanhBao + "]";
	}
	
}
