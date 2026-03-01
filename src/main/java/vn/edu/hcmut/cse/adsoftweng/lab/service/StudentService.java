package vn.edu.hcmut.cse.adsoftweng.lab.service;

import org.springframework.stereotype.Service;
import vn.edu.hcmut.cse.adsoftweng.lab.entity.Student;
import vn.edu.hcmut.cse.adsoftweng.lab.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Student save(Student s) {
        return repo.save(s);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public List<Student> searchByName(String name) {
        return repo.findByNameContaining(name);
    }
}