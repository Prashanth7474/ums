package com.ums.dao;

import com.ums.dto.ClassTimetableRequestDTO;
import com.ums.repository.ClassTimetableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ClassTimetableDaoImpl implements ClassTimetableDao {

    @Autowired
    private ClassTimetableRepository repository;

    @Override
    public ClassTimetableRequestDTO save(ClassTimetableRequestDTO timetable) {
        return repository.save(timetable);
    }

    @Override
    public ClassTimetableRequestDTO update(ClassTimetableRequestDTO timetable) {
        if (timetable.getId() != null && repository.existsById(timetable.getId())) {
            return repository.save(timetable);
        }
        return null;
    }

    @Override
    public List<ClassTimetableRequestDTO> findBySection(String section) {
        return repository.findBySectionOrderByDayOfWeekAscPeriodNumberAsc(section);
    }

    @Override
    public List<ClassTimetableRequestDTO> findAll() {
        return repository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public ClassTimetableRequestDTO findById(Long id) {
        Optional<ClassTimetableRequestDTO> result = repository.findById(id);
        return result.orElse(null);
    }

    // ✅ bulk save
    @Override
    public void saveBulk(List<ClassTimetableRequestDTO> timetableList) {
        repository.saveAll(timetableList);
    }
}
