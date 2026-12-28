package com.tano.sales.detalleorden.test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.tano.sales.datos.detalleorden.projection.DetalleOrdenProjection;
import com.tano.sales.detalleorden.application.dto.DetalleOrdenRequestDto;
import com.tano.sales.detalleorden.application.dto.DetalleOrdenResponseDto;
import com.tano.sales.detalleorden.application.ports.out.DetalleOrdenDatosPort;
import com.tano.sales.detalleorden.application.service.DetalleOrdenServiceImpl;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

/**
 * Unit tests for {@link DetalleOrdenServiceImpl}.
 *
 * <p>Tests cover save, update, findById, findAll, and deleteById methods.
 */
class DetalleOrdenServiceTest {

  @Mock private DetalleOrdenDatosPort detalleOrdenDatosPort;

  @InjectMocks private DetalleOrdenServiceImpl detalleOrdenService;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
  }

  /** Test saving a DetalleOrden. */
  @Test
  @DisplayName("Save DetalleOrden")
  void testSaveDetalleOrden() {
    DetalleOrdenRequestDto requestDto = new DetalleOrdenRequestDto(null, null, null, null, null);
    // minimal setup for requestDto if needed

    DetalleOrdenResponseDto responseDto =
        new DetalleOrdenResponseDto(null, null, null, null, null, null, null);
    when(detalleOrdenDatosPort.save(any())).thenReturn(responseDto);

    DetalleOrdenResponseDto result = detalleOrdenService.save(requestDto);

    assertNotNull(result);
    verify(detalleOrdenDatosPort, times(1)).save(any());
  }

  /** Test updating a DetalleOrden. */
  @Test
  @DisplayName("Update DetalleOrden")
  void testUpdateDetalleOrden() {
    Long id = 1L;
    DetalleOrdenRequestDto requestDto = new DetalleOrdenRequestDto(null, null, null, null, null);

    DetalleOrdenResponseDto responseDto =
        new DetalleOrdenResponseDto(null, null, null, null, null, null, null);
    when(detalleOrdenDatosPort.update(eq(id), any())).thenReturn(responseDto);

    DetalleOrdenResponseDto result = detalleOrdenService.update(id, requestDto);

    assertNotNull(result);
    verify(detalleOrdenDatosPort, times(1)).update(eq(id), any());
  }

  /** Test finding a DetalleOrden by id. */
  @Test
  @DisplayName("Find DetalleOrden by ID")
  void testFindById() {
    Long id = 1L;
    DetalleOrdenProjection projection = mock(DetalleOrdenProjection.class);
    when(detalleOrdenDatosPort.findById(id)).thenReturn(projection);

    DetalleOrdenProjection result = detalleOrdenService.findById(id);

    assertNotNull(result);
    verify(detalleOrdenDatosPort, times(1)).findById(id);
  }

  /** Test finding all DetalleOrden. */
  @Test
  @DisplayName("Find all DetalleOrden")
  void testFindAll() {
    List<DetalleOrdenProjection> list =
        Collections.singletonList(mock(DetalleOrdenProjection.class));
    when(detalleOrdenDatosPort.findAll()).thenReturn(list);

    List<DetalleOrdenProjection> result = detalleOrdenService.findAll();

    assertNotNull(result);
    assertFalse(result.isEmpty());
    verify(detalleOrdenDatosPort, times(1)).findAll();
  }

  /** Test deleting a DetalleOrden by id. */
  @Test
  @DisplayName("Delete DetalleOrden by ID")
  void testDeleteById() {
    Long id = 1L;

    detalleOrdenService.deleteById(id);

    verify(detalleOrdenDatosPort, times(1)).deleteById(id);
  }
}
