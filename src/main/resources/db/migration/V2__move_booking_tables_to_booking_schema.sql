CREATE SCHEMA IF NOT EXISTS booking;

ALTER TABLE public.events SET SCHEMA booking;
ALTER TABLE public.bookings SET SCHEMA booking;
