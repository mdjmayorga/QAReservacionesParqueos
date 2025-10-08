import * as React from 'react';
import Button from '@mui/material/Button';
import TextField from '@mui/material/TextField';
import Grid from '@mui/material/Grid';
import Typography from '@mui/material/Typography';
import Container from '@mui/material/Container';
import Paper from '@mui/material/Paper';
import {tipoestacionamiento} from '../Constans/Tipos'
import { Horarios } from '../Componets/Horarios';
import {IconCargaImg} from '../Componets/IconCargaImg.jsx'
import { Espacios } from '../Componets/Espacios';
import ComboBox from '../Componets/ComboBox';


export  default function NuevoEstacionamiento ({datos,label})
{
    var datosHorario = null
    var datosEspacios = null
    const tomadordatosHorario = (funcion) => (datosHorario=funcion)
    const tomadordatosEspacios = (funcion) => (datosEspacios=funcion)
    const [tipoespacio,settipoespacio] = React.useState(datos!=null ? datos.tipo : 1);
    const [campo_nombre,setcampo_nombre] = React.useState(datos!=null ? datos.nombre:"");
    const [campo_ubicacion,setcampo_ubicacion] = React.useState(datos!=null ? datos.ubicacion:"");
    const [espacios,setespacios] = React.useState(<Espacios key={1} tomadorDato={tomadordatosEspacios} valoresiniciales={datos!=null ? datos.espacios : null}/>)
    const [horarios,sethorarios] = React.useState(<Horarios key={1} tomadorDato={tomadordatosHorario} valoresiniciales={datos!=null ? datos.horarios: null}/>)

    const handleSubmit = () => {
        console.log("data")
        var data = {
            nombre:campo_nombre,
            ubicacion:campo_ubicacion,
            tipo:tipoespacio,
            espacios:datosEspacios(),
            horarios:datosHorario(),
        }
        console.log(data)
    };
    
    const infoDerecha = 
    <React.Fragment>
        <Grid item xs={12} sx={{paddingBottom:5}}>
            <Container sx={{display:"flex" , justifyContent: "center"}} >
                <ComboBox 
                    label="Tipo Estacionamiento" 
                    elementos={tipoestacionamiento} 
                    value={tipoespacio}
                    onChange={settipoespacio}
                    disabled={true}
                /> 
            </Container>   
               
        </Grid>
        <Grid item xs={12}>
            <Container sx={{display:"flex" , justifyContent: "center"}} >
                <TextField
                    name="imagen"
                    disabled={true}
                    required
                    fullWidth
                    id="imagen"
                    label="Carga de Imagen"
                    sx = {{maxWidth: 360, paddingRight: 1}}
                    
                /> 
                <IconCargaImg/>
            </Container>         
        </Grid>
        <Grid item xs={12}>
            {espacios}
        </Grid>
    </React.Fragment>

    const infoIzq = 
    <React.Fragment>  
        <Grid item xs={12} sx={{paddingBlockEnd:5}}>
            <Container  sx={{display:"flex", justifyContent: "center"}} >
                <TextField
                    name="nombre"
                    fullWidth
                    required
                    id="nombre"
                    label="Nombre"
                    autoFocus
                    sx = {{maxWidth: 400}}
                    value={campo_nombre}
                    onChange={(e) => setcampo_nombre(e.target.value)}
                />     
            </Container>
        </Grid>
        <Grid item xs={12} >
            <Container  sx={{display:"flex", justifyContent: "center"}} >
                <TextField
                    name="ubicacion"
                    fullWidth
                    required
                    id="ubicacion"
                    label="Ubicacion"
                    sx = {{maxWidth: 400}}
                    value={campo_ubicacion}
                    onChange={(e) => setcampo_ubicacion(e.target.value)}
                />
            </Container>
        </Grid>
        <Grid item xs={12}>
            {horarios}
        </Grid>
    </React.Fragment>
    


    return( 
            
        <Grid container spacing={2} sx={{ mt: 1 , paddingTop:2}}>
            <Grid item xs={12} lg={6}>
                {infoIzq}
            </Grid>
            <Grid item xs={12} lg={6}>
                {infoDerecha}
            </Grid>
            {label=="" ? null:
                   <Grid item xs={12}> 
                        <Container sx={{display:"flex", justifyContent: 'flex-end' }}>
                            <Button
                                onClick={handleSubmit}
                                size='large'
                                variant="contained"
                                sx={{ mt: 3, mb: 2, align: "center" }}
                                style={{borderRadius: 43}}>
                                    {label}
                            </Button>
                        </Container>
                    </Grid>
            }
        </Grid>
    )
}


