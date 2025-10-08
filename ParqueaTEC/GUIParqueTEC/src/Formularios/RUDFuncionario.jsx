import * as React from 'react';
import Button from '@mui/material/Button';
import TextField from '@mui/material/TextField';
import Grid from '@mui/material/Grid';
import Typography from '@mui/material/Typography';
import Container from '@mui/material/Container';
import Paper from '@mui/material/Paper';
import {discapacidad,tipofuncionario,departamentos} from '../Constans/Tipos'
import ComboBox from '../Componets/ComboBox';


export default function RUFuncionario({label,button,accion,editable})
{
    const [cdepart,setDep] =React.useState(1);
    const [ctipofuncionario,setTFuncionario] = React.useState(1);
    const [cdiscapacidad,setdiscapacidad] = React.useState(1);
    const [campo_id,setcampo_id] = React.useState("");
    const [campo_nombre,setcampo_nombre] = React.useState("");
    const [campo_apellido1,setcampo_apellido1] = React.useState("");
    const [campo_apellido2,setcampo_apellido2] = React.useState("");
    const [campo_telefono,setcampo_telefono] = React.useState("");
    const [campo_email,setcampo_email] = React.useState("");
    const [campo_emailalt,setcampo_emailalt] = React.useState("");

    const setCampos = (resultado) =>
    {
        setcampo_nombre(resultado.nombre)
        setcampo_apellido1(resultado.apellido1)
        setcampo_apellido2(resultado.apellido2)
        setcampo_id(resultado.identificacion)
        setcampo_telefono(resultado.telefono)
        setcampo_email(resultado.correo)
        setcampo_emailalt(resultado.correoalterno)
        setDep(resultado.departamento)
        setTFuncionario(resultado.tipofuncionario)
        setdiscapacidad(resultado.discapacidad)
    }

    const buscar = () =>
    {
        console.log("buscar",campo_nombre);
        var resultado = { nombre: "1234", apellido1: "12345", apellido2: "123456", identificacion: "123", telefono: "1234567", correo: "12345678", correoalterno: "123456789", departamento: 5, tipofuncionario: 3, discapacidad: 2 }
        setCampos(resultado)
    }

    const handleSubmit = (event) => {
        event.preventDefault();
        const data = new FormData(event.currentTarget);
        const info = {
            nombre: campo_nombre,
            apellido1: campo_apellido1,
            apellido2: campo_apellido2,
            identificacion: campo_id,
            telefono: campo_telefono,
            correo: campo_email,
            correoalterno: campo_emailalt,
            departamento:  cdepart,
            tipofuncionario :  ctipofuncionario,
            discapacidad :  cdiscapacidad
          }
        if(accion!==null)
        {
            accion(info)
        }
    };
    return( 
        <Paper>
            <Container  component="form" noValidate onSubmit={handleSubmit} sx={{ mt: 3 }}>
                <Typography
                      component="h3"
                      variant="h"
                      color="inherit"
                      align='center'
                      noWrap
                      sx={{ flexGrow: 1, paddingTop: 3}}>
                     {label}
                </Typography>
                <Grid container spacing={2} sx={{ mt: 1 }}>
                    <Grid item xs={12} sm={6}>
                        <TextField
                            name="id"
                            required
                            fullWidth
                            id="id"
                            autoFocus
                            label="Identificacion"
                            value={campo_id}
                            onChange={(e) => setcampo_id(e.target.value)}
                        />
                    </Grid>
                    <Grid item xs={12} sm={6} >
                        <Container sx={{display:"flex", justifyContent: 'left' }}>
                            <Button
                                size='large'
                                variant="contained"
                                onClick={()=> buscar()}
                                sx={{ mt: 1, mb: 3 }}
                                style={{borderRadius: 43}}>
                                    Buscar
                            </Button>
                        </Container>
                    </Grid>
                </Grid>
                <Grid item sm={12} md={4}>
                        <TextField
                            name="nombre"
                            required
                            fullWidth
                            id="nombre"
                            label="Nombre"
                            value={campo_nombre}
                            onChange={(e) => setcampo_nombre(e.target.value)}
                            disabled={!editable}
                        />
                    </Grid>
                <Grid container spacing={2} sx={{ mt: 1 }}>
                    <Grid item sm={12} md={4}>
                        <TextField
                            disabled={!editable}
                            name="apellido1"
                            required
                            fullWidth
                            id="apellido1"
                            label="Primer Apellido "
                            value={campo_apellido1}
                            onChange={(e) => setcampo_apellido1(e.target.value)}
                        />
                    </Grid>
                    <Grid item sm={12} md={4}>
                        <TextField
                            disabled={!editable}
                            name="apellido2"
                            required
                            fullWidth
                            id="apellido2"
                            label="Segundo Apellido "
                            value={campo_apellido2}
                            onChange={(e) => setcampo_apellido2(e.target.value)}
                        />
                    </Grid>                    
                    <Grid item sm={12} md={4}>
                        <TextField
                            disabled={!editable}
                            name="telefono"
                            required
                            fullWidth
                            id="telefono"
                            label="Telefono Movil"
                            value={campo_telefono}
                            onChange={(e) => setcampo_telefono(e.target.value)}
                        />
                    </Grid>
                    <Grid item sm={12} md={6} >
                        <TextField
                        disabled={!editable}
                        required
                        fullWidth
                        type="email"
                        id="email"
                        label="Correo Institucional"
                        name="email"
                        autoComplete="email"
                        value={campo_email}
                        onChange={(e) => setcampo_email(e.target.value)}
                        />
                    </Grid>
                    <Grid item sm={12} md={6}>
                        <TextField
                        disabled={!editable}
                        required
                        fullWidth
                        id="emailpersonal"
                        label="Correo Alterno"
                        type="email"
                        name="emailpersonal"
                        autoComplete="email"
                        value={campo_emailalt}
                        onChange={(e) => setcampo_emailalt(e.target.value)}
                        />
                    </Grid>
                    <Grid item sm={12} md={4}>
                    <ComboBox 
                            label="Departamento o Area de Trabajo" 
                            elementos={departamentos} 
                            value={cdepart}
                            onChange={setDep}
                            disabled={!editable}
                        />
                    </Grid>
                    <Grid item xs={12} md={4}>
                        <ComboBox 
                            label="Tipo Funcionario" 
                            elementos={tipofuncionario} 
                            value={ctipofuncionario}
                            onChange={setTFuncionario}
                            disabled={!editable}
                        />
                    </Grid>
                    <Grid item xs={12} md={4}>
                        <ComboBox 
                            label="Discapacidad" 
                            elementos={discapacidad} 
                            value={cdiscapacidad}
                            onChange={setdiscapacidad}
                            disabled={!editable}
                        />
                    </Grid>
                </Grid>
                {button}
            </Container>
        </Paper>
    )
}
