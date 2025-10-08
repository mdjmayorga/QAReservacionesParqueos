import * as React from 'react';
import TextField from '@mui/material/TextField';
import Stack from '@mui/material/Stack';
import { Container } from '@mui/material';
import Grid from '@mui/material/Grid';
import ComboBox from './ComboBox';
import {tipoespacios} from '../Constans/Tipos'

export default function LineaHorarios({tomadorDato, indice,datos}) {

    const [cdtipo,setcbtipo] = React.useState(datos!=null ? datos.tipo : 1);
    const [cantidad,setcantidad] = React.useState(datos!=null ? datos.cantidad : 1);
    const [rotulacion,setrotulacion] = React.useState(datos!=null ? datos.rotulacion : "");
    const id =indice

    const getData = () => ({indice:id, datos:{tipo:cdtipo, cantidad:cantidad,rotulacion:rotulacion}})
    
    if(tomadorDato!=null){
        tomadorDato(getData);}

    return (
        <Grid container spacing={1} sx={{ mt: 1}}>
            <Grid item xs={12} sm={12} md={4}  >
                <TextField
                    name="nombre"
                    required
                    fullWidth
                    id="nombre"
                    label="Rotulacion"
                    value={rotulacion}
                    onChange={(e) => setrotulacion(e.target.value)}
                />
            </Grid>
            <Grid item xs={12} sm={12} md={5} >
                <ComboBox 
                    label="Tipo Espacio" 
                    elementos={tipoespacios} 
                    value={cdtipo}
                    onChange={setcbtipo}
                />
            </Grid>  
            <Grid item xs={12} sm={6} md={2}>
                <TextField
                    id="cantidad"
                    label="Cant"
                    type="number"
                    InputLabelProps={{
                        shrink: true,
                    }}
                    value={cantidad}
                    onChange={(e) => setcantidad(e.target.value)}
                    />
            </Grid>
        </Grid>
  );
}