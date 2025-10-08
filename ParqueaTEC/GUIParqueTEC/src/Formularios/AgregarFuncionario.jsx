import * as React from 'react';
import Button from '@mui/material/Button';
import TextField from '@mui/material/TextField';
import Grid from '@mui/material/Grid';
import Autocomplete from '@mui/material/Autocomplete';
import Typography from '@mui/material/Typography';
import Container from '@mui/material/Container';
import Paper from '@mui/material/Paper';
import {discapacidad,tipofuncionario,departamentos} from '../Constans/Tipos'
import axios from "axios";


export  function AgregarFuncionario ()
{
    const [cdepart,setDep] =React.useState({});
    const [ctipofuncionario,setTFuncionario] = React.useState({});
    const [cdiscapacidad,setdiscapacidad] = React.useState({});

    const handleSubmit = (event) => {
        event.preventDefault();
        const data = new FormData(event.currentTarget);
        const info = {
            nombre: data.get('nombre'),
            apellido1: data.get('apellido1'),
            apellido2: data.get('apellido2'),
            identificacion: data.get('id'),
            telefono: data.get('telefono'),
            correo: data.get('email'),
            correoalterno: data.get('emailpersonal'),
            departamento:  cdepart.id,
            tipofuncionario :  ctipofuncionario.id,
            discapacidad :  cdiscapacidad.id
          }
        console.log(info);
        
        const baseUrl="http://localhost:3030/insertarfuncionario";
        const peticionPost=async()=>{
            await axios.post(baseUrl, info)
            .then(response=>{
              console.log("limpiar");
            }).catch(error=>{
              console.log(error);
            })
          }
        peticionPost()
    };
    
    return( 
        <Paper>
            <Container component="form" noValidate onSubmit={handleSubmit} sx={{ mt: 3 }}>
                <Typography
                      component="h3"
                      variant="h"
                      color="inherit"
                      align='center'
                      noWrap
                      sx={{ flexGrow: 1, paddingTop: 3}}>
                     Nuevo Funcionario
                </Typography>
                <Grid container spacing={2} sx={{ mt: 1 }}>
                    <Grid item xs={12} sm={4}>
                        <TextField
                            name="nombre"
                            required
                            fullWidth
                            id="nombre"
                            label="Nombre"
                            autoFocus
                        />
                    </Grid>
                    <Grid item xs={12} sm={4}>
                        <TextField
                            name="apellido1"
                            required
                            fullWidth
                            id="apellido1"
                            label="Primer Apellido "
                        />
                    </Grid>
                    <Grid item xs={12} sm={4}>
                        <TextField
                            name="apellido2"
                            required
                            fullWidth
                            id="apellido2"
                            label="Segundo Apellido "
                        />
                    </Grid>
                    <Grid item xs={12} sm={6}>
                        <TextField
                            name="id"
                            required
                            fullWidth
                            id="id"
                            label="Identificacion"
                        />
                    </Grid>
                    <Grid item xs={12} sm={6}>
                        <TextField
                            name="telefono"
                            required
                            fullWidth
                            id="telefono"
                            label="Telefono Movil"
                        />
                    </Grid>
                    <Grid item xs={12} sm={6} >
                        <TextField
                        required
                        fullWidth
                        type="email"
                        id="email"
                        label="Correo Institucional"
                        name="email"
                        autoComplete="email"
                        />
                    </Grid>
                    <Grid item xs={12} sm={6}>
                        <TextField
                        required
                        fullWidth
                        id="emailpersonal"
                        label="Correo Alterno"
                        type="email"
                        name="emailpersonal"
                        autoComplete="email"
                        />
                    </Grid>
                    <Grid item xs={12} sm={4}>
                        <Autocomplete
                            disablePortal
                            id="departamento"
                            name ="departamento"
                            onChange={(event, value) => setDep(value)}
                            options={departamentos}
                            renderInput={(params) => <TextField {...params} label="Departamento o Area de Trabajo" />}
                        />
                    </Grid>
                    <Grid item xs={12} sm={4}>
                        <Autocomplete
                            disablePortal
                            id="tipofuncionario"
                            name = "tipofuncionario"
                            onChange={(event, value) => setTFuncionario(value)}
                            options={tipofuncionario}
                            renderInput={(params) => <TextField {...params} label="Tipo Funcionario" />}
                        />
                    </Grid>
                    <Grid item xs={12} sm={4}>
                        <Autocomplete
                            disablePortal
                            id="discapacidad"
                            name="discapacidad"
                            options={discapacidad}
                            onChange={(event, value) => setdiscapacidad(value)}
                            renderInput={(params) => <TextField {...params} label="Necesidad Especial" />}
                        />
                    </Grid>

                </Grid>
                <Container sx={{display:"flex", justifyContent: 'flex-end' }}>
                    <Button
                        type="submit"
                        size='large'
                        variant="contained"
                        sx={{ mt: 3, mb: 2, align: "center" }}
                        style={{borderRadius: 43}}>
                            Agregar
                    </Button>
                </Container>
            </Container>
        </Paper>
    )
}
