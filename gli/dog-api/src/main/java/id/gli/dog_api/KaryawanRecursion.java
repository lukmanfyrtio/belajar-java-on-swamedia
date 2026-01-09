package id.gli.dog_api;

import org.json.JSONArray;
import org.json.JSONObject;

public class KaryawanRecursion {
	
	private static final String dataJson = "[\r\n"
			+ "    {\r\n"
			+ "        \"nama\": \"Agus Sasmito\",\r\n"
			+ "        \"jabatan\": \"Direktur Utama\",\r\n"
			+ "        \"Karyawan\": [\r\n"
			+ "            {\r\n"
			+ "                \"nama\": \"Sutejo Adi\",\r\n"
			+ "                \"jabatan\": \"Direktur Keuangan\",\r\n"
			+ "                \"Karyawan\": [\r\n"
			+ "                    {\r\n"
			+ "                        \"nama\": \"Alvin\",\r\n"
			+ "                        \"jabatan\": \"Akuntan\",\r\n"
			+ "                        \"Karyawan\": []\r\n"
			+ "                    }\r\n"
			+ "                ]\r\n"
			+ "            },\r\n"
			+ "            {\r\n"
			+ "                \"nama\": \"Maman Supeno\",\r\n"
			+ "                \"jabatan\": \"Direktur Operasional\",\r\n"
			+ "                \"Karyawan\": [\r\n"
			+ "                    {\r\n"
			+ "                        \"nama\": \"Bela\",\r\n"
			+ "                        \"jabatan\": \"Programmer\",\r\n"
			+ "                        \"Karyawan\": []\r\n"
			+ "                    }\r\n"
			+ "                ]\r\n"
			+ "            }\r\n"
			+ "        ]\r\n"
			+ "    }\r\n"
			+ "]\r\n"
			+ "";

	public static void main(String[] args) {

		// Konversi string JSON menjadi JSONArray
		JSONArray karyawanData = new JSONArray(dataJson);

		// Panggil fungsi rekursif untuk menampilkan data karyawan
		tampilkanKaryawan(karyawanData, 0);
	}

	// Fungsi rekursif untuk menampilkan data karyawan
	public static void tampilkanKaryawan(JSONArray karyawan, int level) {
		for (int i = 0; i < karyawan.length(); i++) {
			JSONObject karyawanObj = karyawan.getJSONObject(i);
			// Menampilkan nama dan jabatan
			String nama = karyawanObj.getString("nama");
			String jabatan = karyawanObj.getString("jabatan");
			System.out.println(" ".repeat(level * 2) + "Nama: " + nama + ", Jabatan: " + jabatan);

			// Jika ada data karyawan di bawahnya, panggil fungsi rekursif lagi
			if (karyawanObj.has("Karyawan")) {
				JSONArray subKaryawan = karyawanObj.getJSONArray("Karyawan");
				tampilkanKaryawan(subKaryawan, level + 1);
			}
		}
	}
}
