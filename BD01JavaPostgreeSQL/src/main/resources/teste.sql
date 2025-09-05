--
-- PostgreSQL database dump
--

\restrict bLUEuWvO5og1MfStaaC7agYCXwradkm118nJr7eI3joXN8xXIvdtaw38ej8odRd

-- Dumped from database version 17.6
-- Dumped by pg_dump version 17.6

-- Started on 2025-09-04 22:18:48

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 217 (class 1259 OID 16389)
-- Name: usuario; Type: TABLE; Schema: public; Owner: ti2cc
--

CREATE TABLE public.usuario (
    codigo integer NOT NULL,
    login text,
    senha text,
    sexo character(1)
);


ALTER TABLE public.usuario OWNER TO ti2cc;

--
-- TOC entry 4787 (class 0 OID 16389)
-- Dependencies: 217
-- Data for Name: usuario; Type: TABLE DATA; Schema: public; Owner: ti2cc
--

COPY public.usuario (codigo, login, senha, sexo) FROM stdin;
1	joao	ti2	M
2	ana	123	F
3	maria	maria	F
4	luciana	luciana	F
5	juliana	juliana	F
6	paula	paula	F
7	marco	marco	F
8	joao	joao	M
9	pedro	pedro	M
10	paulo	paulo	M
\.


--
-- TOC entry 4641 (class 2606 OID 16395)
-- Name: usuario usuario_pkey; Type: CONSTRAINT; Schema: public; Owner: ti2cc
--

ALTER TABLE ONLY public.usuario
    ADD CONSTRAINT usuario_pkey PRIMARY KEY (codigo);


-- Completed on 2025-09-04 22:18:49

--
-- PostgreSQL database dump complete
--

\unrestrict bLUEuWvO5og1MfStaaC7agYCXwradkm118nJr7eI3joXN8xXIvdtaw38ej8odRd

