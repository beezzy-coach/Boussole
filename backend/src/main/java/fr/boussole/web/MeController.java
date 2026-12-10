package fr.boussole.web;

import fr.boussole.model.Student;
import fr.boussole.repository.StudentRepository;
import fr.boussole.service.CurrentStudentService;
import fr.boussole.service.WishListService;
import fr.boussole.web.Dtos.AddWishDto;
import fr.boussole.web.Dtos.ProfileDto;
import fr.boussole.web.Dtos.ProfileUpdateDto;
import fr.boussole.web.Dtos.WishListDto;
import jakarta.validation.Valid;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Profil et liste de vœux de l'élève connecté. */
@RestController
@RequestMapping("/api/me")
public class MeController {

    private final CurrentStudentService currentStudent;
    private final StudentRepository students;
    private final WishListService wishList;

    public MeController(CurrentStudentService currentStudent, StudentRepository students, WishListService wishList) {
        this.currentStudent = currentStudent;
        this.students = students;
        this.wishList = wishList;
    }

    @GetMapping
    public ProfileDto profile() {
        return ProfileDto.of(currentStudent.get());
    }

    @PutMapping
    @Transactional
    public ProfileDto update(@RequestBody @Valid ProfileUpdateDto update) {
        Student s = currentStudent.get();
        s.setBacType(update.bacType());
        s.setExpectedMention(update.expectedMention());
        s.setSpecialties(update.specialties());
        return ProfileDto.of(students.save(s));
    }

    @GetMapping("/voeux")
    @Transactional(readOnly = true)
    public WishListDto wishes() {
        return WishListDto.of(wishList.of(currentStudent.get()), WishListService.MAX_WISHES);
    }

    @PostMapping("/voeux")
    @Transactional
    public WishListDto addWish(@RequestBody @Valid AddWishDto body) {
        return WishListDto.of(wishList.add(currentStudent.get(), body.formationId()), WishListService.MAX_WISHES);
    }

    @DeleteMapping("/voeux/{formationId}")
    @Transactional
    public WishListDto removeWish(@PathVariable long formationId) {
        return WishListDto.of(wishList.remove(currentStudent.get(), formationId), WishListService.MAX_WISHES);
    }
}
