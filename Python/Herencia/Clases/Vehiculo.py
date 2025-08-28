class Vehiculo:
    def __init__(self, Fecha_fabricacion, Vin_chasis, Vin_motor):
        self._Fecha_fabricacion = Fecha_fabricacion
        self._Vin_chasis = Vin_chasis
        self._Vin_motor = Vin_motor

    def imprimir(self):
        print(self._Fecha_fabricacion)
        print(self._Vin_chasis)
        print(self._Vin_motor)