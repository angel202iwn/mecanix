package com.mecanix.config;

import com.mecanix.model.*;
import com.mecanix.repository.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RolRepository rolRepository;
    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final VehiculoRepository vehiculoRepository;
    private final RepuestoRepository repuestoRepository;
    private final OrdenTrabajoRepository ordenTrabajoRepository;
    private final DetalleOrdenRepository detalleOrdenRepository;
    private final MovimientoInventarioRepository movimientoInventarioRepository;
    private final DocumentoEmitidoRepository documentoEmitidoRepository;
    private final CitaTallerRepository citaTallerRepository;
    private final AuditoriaLogRepository auditoriaLogRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RolRepository rolRepository,
                           UsuarioRepository usuarioRepository,
                           ClienteRepository clienteRepository,
                           VehiculoRepository vehiculoRepository,
                           RepuestoRepository repuestoRepository,
                           OrdenTrabajoRepository ordenTrabajoRepository,
                           DetalleOrdenRepository detalleOrdenRepository,
                           MovimientoInventarioRepository movimientoInventarioRepository,
                           DocumentoEmitidoRepository documentoEmitidoRepository,
                           CitaTallerRepository citaTallerRepository,
                           AuditoriaLogRepository auditoriaLogRepository,
                           PasswordEncoder passwordEncoder) {
        this.rolRepository = rolRepository;
        this.usuarioRepository = usuarioRepository;
        this.clienteRepository = clienteRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.repuestoRepository = repuestoRepository;
        this.ordenTrabajoRepository = ordenTrabajoRepository;
        this.detalleOrdenRepository = detalleOrdenRepository;
        this.movimientoInventarioRepository = movimientoInventarioRepository;
        this.documentoEmitidoRepository = documentoEmitidoRepository;
        this.citaTallerRepository = citaTallerRepository;
        this.auditoriaLogRepository = auditoriaLogRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        LocalDateTime fechaArranque = LocalDate.of(2026, 7, 1).atTime(7, 30);

        // 1. Roles y Usuarios del sistema + registro en Bitácora
        if (rolRepository.count() == 0) {
            Rol adminRol = crearRol("ADMIN");
            Rol recepRol = crearRol("RECEPCIONISTA");
            Rol mecRol = crearRol("MECANICO");
            Rol cliRol = crearRol("CLIENTE");

            crearUsuario("Steven Alpízar", "admin@mecanix.com", "123456", adminRol);
            crearUsuario("Valeria Montoya", "admin2@mecanix.com", "123456", adminRol);

            crearUsuario("Camila Torres", "recepcion@mecanix.com", "123456", recepRol);
            crearUsuario("Sofía Benavides", "recepcion2@mecanix.com", "123456", recepRol);

            crearUsuario("Carlos Mendoza", "mecanico@mecanix.com", "123456", mecRol);
            crearUsuario("Lucía Paredes", "mecanico2@mecanix.com", "123456", mecRol);
            crearUsuario("Héctor Ramírez", "h.ramirez@mecanix.com", "123456", mecRol);
            crearUsuario("Marco Antonio Silva", "m.silva@mecanix.com", "123456", mecRol);
            crearUsuario("Renzo Huamán", "r.huaman@mecanix.com", "123456", mecRol);
            crearUsuario("Fernando Castillo", "f.castillo@mecanix.com", "123456", mecRol);

            crearUsuario("Walter Quesada", "cliente@mecanix.com", "123456", cliRol);
            crearUsuario("Andrea Salgado Ríos", "andrea.salgado@correo.com", "123456", cliRol);
            crearUsuario("Jorge Quispe Huamán", "jorge.quispe@correo.com", "123456", cliRol);
            crearUsuario("Transportes Sur Andino SAC", "flota@surandino.pe", "123456", cliRol);
            crearUsuario("Agroexportadora Valle de Ica SRL", "logistica@valledeica.pe", "123456", cliRol);

            registrarBitacora(
                    "SEGURIDAD",
                    "Configuración inicial de roles (ADMIN, RECEPCIONISTA, MECANICO, CLIENTE) y cuentas del equipo",
                    "Steven Alpízar",
                    fechaArranque
            );
        }

        // 2. Catálogo amplio de 18 Repuestos + Kardex + Bitácora
        List<Repuesto> repuestos = new ArrayList<>();
        if (repuestoRepository.count() == 0) {
            repuestos.add(crearRepuesto("REP-001", "Filtro de Aceite Sintético 5W-30", 52.0, 140));
            repuestos.add(crearRepuesto("REP-002", "Pastillas de Freno Delanteras Cerámicas", 155.0, 95));
            repuestos.add(crearRepuesto("REP-003", "Bujías Iridium (Set x4)", 125.0, 85));
            repuestos.add(crearRepuesto("REP-004", "Aceite Motor Full Sintético 5W-30 (Galón)", 175.0, 130));
            repuestos.add(crearRepuesto("REP-005", "Filtro de Aire Acondicionado / Cabina", 42.0, 90));
            repuestos.add(crearRepuesto("REP-006", "Kit de Embrague / Disco, Plato y Collarín", 460.0, 45));
            repuestos.add(crearRepuesto("REP-007", "Batería 12V 70Ah Libre Mantenimiento", 335.0, 50));
            repuestos.add(crearRepuesto("REP-008", "Amortiguador Delantero Reforzado", 215.0, 64));
            repuestos.add(crearRepuesto("REP-009", "Correa de Distribución y Tensor", 245.0, 55));
            repuestos.add(crearRepuesto("REP-010", "Refrigerante Orgánico Concentrado (4L)", 58.0, 110));
            repuestos.add(crearRepuesto("REP-011", "Discos de Freno Ventilados (Par)", 280.0, 52));
            repuestos.add(crearRepuesto("REP-012", "Bomba de Agua Automotriz", 190.0, 48));
            repuestos.add(crearRepuesto("REP-013", "Filtro de Combustible / Petróleo", 68.0, 105));
            repuestos.add(crearRepuesto("REP-014", "Rótula de Suspensión Inferior", 95.0, 70));
            repuestos.add(crearRepuesto("REP-015", "Terminal de Dirección Reforzado", 85.0, 72));
            repuestos.add(crearRepuesto("REP-016", "Aceite de Caja / Transmisión ATF (Litro)", 64.0, 95));
            repuestos.add(crearRepuesto("REP-017", "Sensor de Oxígeno / Lambda", 185.0, 36));
            repuestos.add(crearRepuesto("REP-018", "Plumillas / Escobillas Limpiaparabrisas (Par)", 45.0, 80));

            LocalDateTime fechaCarga = LocalDate.of(2026, 7, 1).atTime(8, 0);
            for (int rIdx = 0; rIdx < repuestos.size(); rIdx++) {
                Repuesto r = repuestos.get(rIdx);
                LocalDateTime momentoIngreso = fechaCarga.plusMinutes(rIdx * 2L);

                MovimientoInventario ingreso = new MovimientoInventario(
                        r, "INGRESO_STOCK", r.getStock(), 0, r.getStock(),
                        "-", "Ingreso inicial de almacén al iniciar operación", "Steven Alpízar"
                );
                ingreso.setFechaHora(momentoIngreso);
                movimientoInventarioRepository.save(ingreso);

                registrarBitacora(
                        "ALMACEN",
                        "Registró stock inicial de " + r.getCodigo() + " · " + r.getNombre() + " (" + r.getStock() + " und.)",
                        "Steven Alpízar",
                        momentoIngreso
                );
            }
        } else {
            repuestos.addAll(repuestoRepository.findAll());
        }

        // 3. 4 Clientes Particulares + 3 Flotas de Empresas (3 autos de distinta marca por cliente)
        if (clienteRepository.count() == 0) {
            Cliente cli1 = crearCliente("72849102", "Walter Quesada", "956123456", "cliente@mecanix.com");
            Cliente cli2 = crearCliente("45891234", "Andrea Salgado Ríos", "945112233", "andrea.salgado@correo.com");
            Cliente cli3 = crearCliente("70192834", "Jorge Quispe Huamán", "978334455", "jorge.quispe@correo.com");
            Cliente cli4 = crearCliente("41928374", "Ricardo Paredes Soto", "965221100", "r.paredes@correo.com");

            Cliente flota1 = crearCliente("20601948271", "Transportes Sur Andino SAC", "987456123", "flota@surandino.pe");
            Cliente flota2 = crearCliente("20541982310", "Agroexportadora Valle de Ica SRL", "990887766", "logistica@valledeica.pe");
            Cliente flota3 = crearCliente("20604411229", "Servicios Logísticos Huacachina SA", "988445566", "operaciones@huacachina.pe");

            // 3 vehículos de distinta marca para cada cliente particular
            crearVehiculo("ABC-123", "Toyota", "Hilux 4x4 SRV", 2023, cli1);
            crearVehiculo("M2P-904", "Kia", "Sportage GT-Line", 2024, cli1);
            crearVehiculo("H6Q-118", "Mazda", "CX-5", 2022, cli1);

            crearVehiculo("B8R-215", "Hyundai", "Tucson 2.0", 2023, cli2);
            crearVehiculo("G1M-872", "Toyota", "Corolla Cross", 2024, cli2);
            crearVehiculo("Q8F-259", "Suzuki", "Vitara AllGrip", 2022, cli2);

            crearVehiculo("F7K-319", "Nissan", "Frontier NP300", 2021, cli3);
            crearVehiculo("C3T-640", "Mitsubishi", "L200 GLS", 2022, cli3);
            crearVehiculo("W9P-514", "Chevrolet", "Tracker Turbo", 2023, cli3);

            crearVehiculo("J4W-530", "Toyota", "Yaris Sedan", 2022, cli4);
            crearVehiculo("K9X-624", "Kia", "Cerato", 2023, cli4);
            crearVehiculo("S1J-467", "Hyundai", "Accent GL", 2024, cli4);

            // Unidades de flota empresarial (distintas marcas y modelos por empresa)
            crearVehiculo("D4F-782", "Toyota", "Hilux 4x2 Flota", 2023, flota1);
            crearVehiculo("A2C-990", "Mitsubishi", "Montero Sport", 2022, flota1);
            crearVehiculo("T6L-182", "Nissan", "NP300 Cabina Simple", 2023, flota1);
            crearVehiculo("Y7T-305", "Hyundai", "H-1 Cargo", 2022, flota1);

            crearVehiculo("A9L-551", "Toyota", "Fortuner 2.8", 2024, flota2);
            crearVehiculo("N7B-745", "Chevrolet", "N400 Max", 2022, flota2);
            crearVehiculo("R5H-903", "Ford", "Ranger XLT", 2023, flota2);
            crearVehiculo("X2R-729", "Isuzu", "D-Max 4x4", 2023, flota2);

            crearVehiculo("E5N-409", "Nissan", "Sentra 2.0", 2022, flota3);
            crearVehiculo("L2Z-391", "Toyota", "Avanza", 2023, flota3);
            crearVehiculo("V4N-638", "Hyundai", "Creta", 2024, flota3);
            crearVehiculo("Z5V-841", "Kia", "K2700 Furgón", 2022, flota3);

            registrarBitacora(
                    "ORDENES",
                    "Registró cartera de 4 clientes particulares y 3 flotas empresariales (24 vehículos multimarca)",
                    "Camila Torres",
                    LocalDate.of(2026, 7, 1).atTime(8, 35)
            );
        }

        // 4. 96 Órdenes frecuentes entre 01/07/2026 y 30/11/2026 (ingresos > S/ 58,000) + Kardex + Bitácora
        if (ordenTrabajoRepository.count() == 0) {
            List<Vehiculo> vehiculos = vehiculoRepository.findAll();
            List<Usuario> mecanicos = usuarioRepository.findAll().stream()
                    .filter(u -> u.getRol() != null && "MECANICO".equalsIgnoreCase(u.getRol().getNombre()))
                    .toList();

            LocalDate inicio = LocalDate.of(2026, 7, 1);
            LocalDate fin = LocalDate.of(2026, 11, 30);
            long totalDiasRango = java.time.temporal.ChronoUnit.DAYS.between(inicio, fin);

            String[] serviciosTaller = {
                "Revisión periódica y mantenimiento preventivo de flota",
                "Cambio de aceite sintético, filtro de aceite y filtro de cabina",
                "Revisión de frenos, cambio de pastillas cerámicas y discos",
                "Diagnóstico computarizado y afinamiento con bujías Iridium",
                "Revisión de suspensión delantera, amortiguadores y rótulas",
                "Cambio de kit de embrague y purga de sistema hidráulico",
                "Cambio de correa de distribución, tensor y bomba de agua",
                "Revisión eléctrica, diagnóstico de carga, batería y sensores"
            };

            String[] metodosPago = {"EFECTIVO", "YAPE_PLIN", "TARJETA", "TRANSFERENCIA"};

            int cantidadOrdenes = 96;
            int corrDocBoleta = 1;
            int corrDocCot = 1;

            for (int i = 0; i < cantidadOrdenes; i++) {
                Vehiculo v = (i % 4 == 0)
                        ? vehiculos.get(i % 12)
                        : vehiculos.get(12 + (i % (vehiculos.size() - 12)));

                long diasOffset = (i * totalDiasRango) / Math.max(1, cantidadOrdenes - 1);
                LocalDate fechaDia = inicio.plusDays(diasOffset);
                LocalDateTime fechaIngreso = fechaDia.atTime(LocalTime.of(8 + (i % 8), (i * 11) % 60));

                String falla = serviciosTaller[i % serviciosTaller.length];
                Repuesto repUsado = repuestos.get(i % repuestos.size());
                int cantRepuesto = (i % 3 == 0) ? 2 : 1;
                if (cantRepuesto > repUsado.getStock()) {
                    cantRepuesto = Math.max(1, repUsado.getStock());
                }

                double manoObra = 260.0 + ((i % 7) * 55.0);
                double subtotalRepuesto = (repUsado.getStock() > 0) ? (repUsado.getPrecioUnitario() * cantRepuesto) : 0.0;
                double totalBase = Math.round((manoObra + subtotalRepuesto) * 100.0) / 100.0;

                Usuario mecAsignado = null;
                if (!mecanicos.isEmpty() && i % 6 != 0) {
                    mecAsignado = mecanicos.get(i % mecanicos.size());
                }

                String estadoOrden;
                if (i < cantidadOrdenes - 3) {
                    estadoOrden = "LISTO";
                } else if (i == cantidadOrdenes - 3) {
                    estadoOrden = "EN_REPARACION";
                } else if (i == cantidadOrdenes - 2) {
                    estadoOrden = "EN_DIAGNOSTICO";
                } else {
                    estadoOrden = "PENDIENTE";
                }

                String recepcionistaTurno = (i % 2 == 0) ? "Camila Torres" : "Sofía Benavides";

                OrdenTrabajo ot = new OrdenTrabajo();
                ot.setCodigoOrden("OT-2026-" + String.format("%04d", i + 1));
                ot.setDescripcionFalla(falla);
                ot.setInformacionAdicional("Odómetro: " + (30000 + i * 1650) + " km · Unidad de " + v.getCliente().getNombreCompleto());
                ot.setCostoEstimado(totalBase);
                ot.setEstado(estadoOrden);
                ot.setFechaIngreso(fechaIngreso);
                ot.setVehiculo(v);
                ot.setMecanicoAsignado(mecAsignado);

                if ("LISTO".equals(estadoOrden) && i < cantidadOrdenes - 2) {
                    ot.setEstadoPago("PAGADO");
                    ot.setMetodoPago(metodosPago[i % metodosPago.length]);
                    ot.setFechaPago(fechaIngreso.plusHours(3));
                } else {
                    ot.setEstadoPago("PENDIENTE_PAGO");
                }

                OrdenTrabajo guardada = ordenTrabajoRepository.save(ot);

                String infoAsignacion = mecAsignado != null
                        ? ("asignada a " + mecAsignado.getNombreCompleto())
                        : "en bolsa general";
                registrarBitacora(
                        "ORDENES",
                        "Creó orden " + guardada.getCodigoOrden() + " para placa " + v.getPlaca() + " (" + infoAsignacion + ")",
                        recepcionistaTurno,
                        fechaIngreso
                );

                DetalleServicio ds = new DetalleServicio();
                ds.setOrdenTrabajo(guardada);
                ds.setDescripcion("Mano de obra: " + falla);
                ds.setCantidad(1);
                ds.setHorasTecnicas(1.5 + (i % 4) * 0.5);
                ds.setPrecioUnitario(manoObra);
                detalleOrdenRepository.save(ds);

                if (repUsado.getStock() > 0 && cantRepuesto > 0) {
                    int stockAnterior = repUsado.getStock();
                    repUsado.descontarStock(cantRepuesto);
                    repuestoRepository.save(repUsado);

                    DetalleRepuesto dr = new DetalleRepuesto();
                    dr.setOrdenTrabajo(guardada);
                    dr.setRepuesto(repUsado);
                    dr.setDescripcion(repUsado.getNombre());
                    dr.setCantidad(cantRepuesto);
                    dr.setPrecioUnitario(repUsado.getPrecioUnitario());
                    detalleOrdenRepository.save(dr);

                    String respMov = mecAsignado != null ? mecAsignado.getNombreCompleto() : recepcionistaTurno;
                    LocalDateTime fechaDespacho = fechaIngreso.plusMinutes(25);

                    MovimientoInventario mov = new MovimientoInventario(
                            repUsado,
                            "USO_ORDEN",
                            -cantRepuesto,
                            stockAnterior,
                            repUsado.getStock(),
                            guardada.getCodigoOrden(),
                            "Despacho para " + v.getPlaca() + " (" + v.getCliente().getNombreCompleto() + ")",
                            respMov
                    );
                    mov.setOrdenTrabajo(guardada);
                    mov.setFechaHora(fechaDespacho);
                    movimientoInventarioRepository.save(mov);

                    registrarBitacora(
                            "ALMACEN",
                            "Usó " + cantRepuesto + "x " + repUsado.getNombre() + " (" + repUsado.getCodigo() + ") en " + guardada.getCodigoOrden() + " [Stock: " + stockAnterior + " -> " + repUsado.getStock() + "]",
                            respMov,
                            fechaDespacho
                    );
                }

                if (!"PENDIENTE".equals(estadoOrden) && mecAsignado != null) {
                    registrarBitacora(
                            "ORDENES",
                            "Cambió estado de " + guardada.getCodigoOrden() + " a " + estadoOrden,
                            mecAsignado.getNombreCompleto(),
                            fechaIngreso.plusHours(2)
                    );
                }

                if ("LISTO".equals(estadoOrden) && i % 2 == 0) {
                    String numBoleta = "BOL-2026-" + String.format("%04d", corrDocBoleta++);
                    double totalConIgv = Math.round(totalBase * 1.18 * 100.0) / 100.0;
                    String emisor = (i % 4 == 0) ? "Steven Alpízar" : recepcionistaTurno;
                    LocalDateTime fechaDoc = fechaIngreso.plusHours(3);

                    registrarDoc(numBoleta, "BOLETA", v.getCliente().getNombreCompleto(), v.getPlaca(), totalConIgv, emisor, guardada, fechaDoc);
                    registrarBitacora(
                            "DOCUMENTOS",
                            "Emitió " + numBoleta + " (BOLETA) y confirmó pago (" + guardada.getMetodoPago() + ") por S/ " + String.format("%.2f", totalConIgv),
                            emisor,
                            fechaDoc
                    );
                } else if (i % 8 == 0) {
                    String numCot = "COT-2026-" + String.format("%04d", corrDocCot++);
                    double totalConIgv = Math.round(totalBase * 1.18 * 100.0) / 100.0;
                    LocalDateTime fechaCot = fechaIngreso.plusMinutes(45);

                    registrarDoc(numCot, "COTIZACION", v.getCliente().getNombreCompleto(), v.getPlaca(), totalConIgv, recepcionistaTurno, guardada, fechaCot);
                    registrarBitacora(
                            "DOCUMENTOS",
                            "Emitió " + numCot + " (COTIZACION) para " + v.getPlaca() + " por S/ " + String.format("%.2f", totalConIgv),
                            recepcionistaTurno,
                            fechaCot
                    );
                }
            }

            // 5. Citas programadas y atendidas + registro en Bitácora
            String[] motivosCita = {
                "Revisión periódica de flota y escaneo OBD-II",
                "Mantenimiento 10,000 km + cambio de aceite",
                "Revisión de frenos y suspensión",
                "Diagnóstico por ruido en tren delantero"
            };
            String[] estadosCita = {"ATENDIDA", "CONFIRMADA", "PENDIENTE", "CANCELADA"};
            for (int c = 0; c < 10; c++) {
                Vehiculo vc = vehiculos.get((c * 2) % vehiculos.size());
                LocalDateTime fechaCita = LocalDate.of(2026, 11, 12).plusDays(c).atTime(9 + (c % 6), 0);

                CitaTaller cita = new CitaTaller();
                cita.setFechaHoraCita(fechaCita);
                cita.setClienteNombre(vc.getCliente().getNombreCompleto());
                cita.setClienteEmail(vc.getCliente().getEmail());
                cita.setClienteTelefono(vc.getCliente().getTelefono());
                cita.setPlacaVehiculo(vc.getPlaca());
                cita.setMotivo(motivosCita[c % motivosCita.length]);
                cita.setEstado(estadosCita[c % estadosCita.length]);
                cita.setRegistradoPor("Camila Torres");
                cita.setCliente(vc.getCliente());
                cita.setVehiculo(vc);
                CitaTaller citaGuardada = citaTallerRepository.save(cita);

                registrarBitacora(
                        "ORDENES",
                        "Agendó cita #" + citaGuardada.getIdCita() + " (" + vc.getPlaca() + " · " + citaGuardada.getMotivo() + ") [" + citaGuardada.getEstado() + "]",
                        "Camila Torres",
                        fechaCita.minusDays(1)
                );
            }
        }
    }

    private void registrarBitacora(String modulo, String accion, String responsable, LocalDateTime fechaHora) {
        AuditoriaLog log = new AuditoriaLog(modulo, accion, responsable);
        log.setFechaHora(fechaHora);
        usuarioRepository.findAll().stream()
                .filter(u -> responsable != null && (responsable.equalsIgnoreCase(u.getNombreCompleto())
                        || responsable.equalsIgnoreCase(u.getEmail())))
                .findFirst()
                .ifPresent(log::setUsuario);
        auditoriaLogRepository.save(log);
    }

    private Rol crearRol(String nombre) {
        Rol rol = new Rol();
        rol.setNombre(nombre);
        return rolRepository.save(rol);
    }

    private void crearUsuario(String nombre, String email, String rawPassword, Rol rol) {
        Usuario user = new Usuario();
        user.setNombreCompleto(nombre);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setActivo(true);
        user.setRol(rol);
        usuarioRepository.save(user);
    }

    private Repuesto crearRepuesto(String codigo, String nombre, Double precio, Integer stock) {
        Repuesto r = new Repuesto();
        r.setCodigo(codigo);
        r.setNombre(nombre);
        r.setPrecioUnitario(precio);
        r.setStock(stock);
        return repuestoRepository.save(r);
    }

    private Cliente crearCliente(String dniRuc, String nombre, String telefono, String email) {
        Cliente c = new Cliente();
        c.setDniRuc(dniRuc);
        c.setNombreCompleto(nombre);
        c.setTelefono(telefono);
        c.setEmail(email);
        return clienteRepository.save(c);
    }

    private Vehiculo crearVehiculo(String placa, String marca, String modelo, Integer anio, Cliente cliente) {
        Vehiculo v = new Vehiculo();
        v.setPlaca(placa);
        v.setMarca(marca);
        v.setModelo(modelo);
        v.setAnio(anio);
        v.setCliente(cliente);
        return vehiculoRepository.save(v);
    }

    private void registrarDoc(String numero, String tipo, String cliente, String placa, Double total,
                              String emisor, OrdenTrabajo ot, LocalDateTime fechaEmision) {
        DocumentoEmitido doc = new DocumentoEmitido();
        doc.setNumeroDocumento(numero);
        doc.setTipoDocumento(tipo);
        doc.setClienteNombre(cliente);
        doc.setPlacaVehiculo(placa);
        doc.setMontoTotal(total);
        doc.setEmitidoPor(emisor);
        doc.setOrdenTrabajo(ot);
        doc.setFechaEmision(fechaEmision);
        documentoEmitidoRepository.save(doc);
    }
}