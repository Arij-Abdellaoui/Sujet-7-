package esprit.arijmobilite.service;

import esprit.arijmobilite.entity.Etudiant;
import esprit.arijmobilite.repository.EtudiantRepository;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

@Service
public class EtudiantService {
    @Autowired
    private EtudiantRepository etudiantRepository;

    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }

    public Etudiant save(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    public Etudiant findById(Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        etudiantRepository.deleteById(id);
    }
    public Etudiant findByIdentifiant(String identifiant) {
        return etudiantRepository.findByIdentifiant(identifiant);
    }


    public String importExcel(MultipartFile file) {
        try (InputStream is = file.getInputStream(); Workbook workbook = new XSSFWorkbook(is)) {
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();

            if (rows.hasNext()) rows.next();

            while (rows.hasNext()) {
                Row currentRow = rows.next();

                Etudiant etudiant = new Etudiant();

                Cell cellIdentifiant = currentRow.getCell(0);
                Cell cellNom = currentRow.getCell(1);
                Cell cellPrenom = currentRow.getCell(2);
                Cell cellEmail = currentRow.getCell(3);
                Cell cellMoyenne = currentRow.getCell(4);
                Cell cellLangue = currentRow.getCell(5);
                Cell cellCertificat = currentRow.getCell(6);
                Cell cellClasse = currentRow.getCell(7);

                etudiant.setIdentifiant(cellIdentifiant != null ? cellIdentifiant.getStringCellValue() : "");
                etudiant.setNom(cellNom != null ? cellNom.getStringCellValue() : "");
                etudiant.setPrenom(cellPrenom != null ? cellPrenom.getStringCellValue() : "");
                etudiant.setEmail(cellEmail != null ? cellEmail.getStringCellValue() : "");
                etudiant.setMoyenne(cellMoyenne != null ? String.valueOf(cellMoyenne.getNumericCellValue()) : "");
                etudiant.setLangue(cellLangue != null ? cellLangue.getStringCellValue() : "");
                etudiant.setCertificat(cellCertificat != null ? cellCertificat.getStringCellValue() : "");
                etudiant.setClasse(cellClasse != null ? cellClasse.getStringCellValue() : "");

                etudiantRepository.save(etudiant);
            }

            return "Import réussi !";
        } catch (Exception e) {
            e.printStackTrace();
            return "Erreur lors de l'import : " + e.getMessage();
        }
    }

}
