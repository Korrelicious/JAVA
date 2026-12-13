package org.example.service;
import org.example.exception.BookingNotFoundException;
import org.example.model.Booking;
import org.example.repository.BookingRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository){
        this.bookingRepository = bookingRepository;
    }

    public List<Booking> getAllBookings(){
        return bookingRepository.findAll();
    }

    public Booking createBooking(Booking booking){
        return bookingRepository.save(booking);
    }

    public Booking getBookingById(Long id){
        return bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

    }

    public Booking updateBooking(Long id, Booking updatedBooking) {
        Booking existing = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

        existing.setName(updatedBooking.getName());
        existing.setEmail(updatedBooking.getEmail());
        existing.setDateTime(updatedBooking.getDateTime());
        existing.setNumberOfPeople(updatedBooking.getNumberOfPeople());
        existing.setStatus(updatedBooking.getStatus());

        return bookingRepository.save(existing);
    }

    public void deleteBooking(Long id){
        if(!bookingRepository.existsById(id)){
            throw new BookingNotFoundException(id);
        }


        bookingRepository.deleteById(id);
    }

}
