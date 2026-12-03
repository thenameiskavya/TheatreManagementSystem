package com.theatre.booking.service;

import com.theatre.booking.dto.TheatreBookingDTO;
import com.theatre.booking.entity.TheatreBooking;
import com.theatre.booking.exception.ResourceNotFoundException;
import com.theatre.booking.repository.TheatreRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class TheatreServiceImpl implements TheatreService {

    // e.g. 06:30 PM, 6:30 pm, 11:05 AM
    private static final Pattern TIME_PATTERN =
            Pattern.compile("^(0?[1-9]|1[0-2]):[0-5][0-9]\\s?(AM|PM)$", Pattern.CASE_INSENSITIVE);

    private final TheatreRepository repo;

    @Value("${theatre.unit-price}")
    private BigDecimal unitPrice;

    public TheatreServiceImpl(TheatreRepository repo) {
        this.repo = repo;
    }

    private void validate(TheatreBookingDTO dto) {
        if (dto.getSeatsBooked() == null || dto.getSeatsBooked() <= 0) {
            throw new IllegalArgumentException("Seats booked must be greater than 0");
        }
        if (dto.getShowTime() == null || !TIME_PATTERN.matcher(dto.getShowTime().trim()).matches()) {
            throw new IllegalArgumentException("Show time must be in format hh:mm AM/PM, e.g. 06:30 PM");
        }
    }

    // TotalAmount = SeatsBooked x UnitPrice (price from request, else configured default)
    private BigDecimal calculateTotal(int seats, BigDecimal price) {
        BigDecimal p = (price != null) ? price : unitPrice;
        return p.multiply(BigDecimal.valueOf(seats)).setScale(2, java.math.RoundingMode.HALF_UP);
    }

    @Override
    public TheatreBookingDTO addBooking(TheatreBookingDTO dto) {
        validate(dto);
        TheatreBooking b = toEntity(dto);
        b.setTotalAmount(calculateTotal(b.getSeatsBooked(), dto.getUnitPrice()));
        return toDto(repo.save(b));
    }

    @Override
    public List<TheatreBookingDTO> getAllBookings() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public TheatreBookingDTO getBookingById(Integer id) {
        return toDto(find(id));
    }

    @Override
    public TheatreBookingDTO updateBooking(Integer id, TheatreBookingDTO dto) {
        validate(dto);
        TheatreBooking b = find(id);
        b.setCustomerName(dto.getCustomerName());
        b.setMovieName(dto.getMovieName());
        b.setShowDate(dto.getShowDate());
        b.setShowTime(dto.getShowTime().trim());
        b.setSeatsBooked(dto.getSeatsBooked());
        b.setTotalAmount(calculateTotal(dto.getSeatsBooked(), dto.getUnitPrice()));
        return toDto(repo.save(b));
    }

    @Override
    public void cancelBooking(Integer id) {
        repo.delete(find(id));
    }

    @Override
    public List<TheatreBookingDTO> getByDate(LocalDate date) {
        return repo.findByShowDate(date).stream().map(this::toDto).toList();
    }

    @Override
    public List<TheatreBookingDTO> getByMovie(String movieName) {
        return repo.findByMovieNameIgnoreCase(movieName).stream().map(this::toDto).toList();
    }

    @Override
    public List<TheatreBookingDTO> getByCustomer(String customerName) {
        return repo.findByCustomerNameIgnoreCase(customerName).stream().map(this::toDto).toList();
    }

    private TheatreBooking find(Integer id) {
        return repo.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Booking not found with id " + id));
    }

    private TheatreBooking toEntity(TheatreBookingDTO d) {
        TheatreBooking b = new TheatreBooking();
        b.setCustomerName(d.getCustomerName());
        b.setMovieName(d.getMovieName());
        b.setShowDate(d.getShowDate());
        b.setShowTime(d.getShowTime().trim());
        b.setSeatsBooked(d.getSeatsBooked());
        return b;
    }

    private TheatreBookingDTO toDto(TheatreBooking b) {
        TheatreBookingDTO d = new TheatreBookingDTO();
        d.setBookingId(b.getBookingId());
        d.setCustomerName(b.getCustomerName());
        d.setMovieName(b.getMovieName());
        d.setShowDate(b.getShowDate());
        d.setShowTime(b.getShowTime());
        d.setSeatsBooked(b.getSeatsBooked());
        d.setTotalAmount(b.getTotalAmount());
        if (b.getSeatsBooked() != null && b.getSeatsBooked() > 0 && b.getTotalAmount() != null) {
            d.setUnitPrice(b.getTotalAmount().divide(BigDecimal.valueOf(b.getSeatsBooked()), 2, java.math.RoundingMode.HALF_UP));
        }
        return d;
    }
}
