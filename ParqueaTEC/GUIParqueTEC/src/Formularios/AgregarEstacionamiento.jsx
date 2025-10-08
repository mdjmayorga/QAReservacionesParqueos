import NuevoEstacionamiento from "./NuevoEstacionamiento";
import Typography from '@mui/material/Typography';
import Container from '@mui/material/Container';
import { Paper } from "@mui/material";

export  function AgregarEstacionamiento ()
{
   return(
    <Paper>
        <Container  noValidate sx={{ mt: 3, paddingBottom:3}}>
            <Typography
                component="h3"
                variant="h"
                color="inherit"
                align='center'
                noWrap
                sx={{ flexGrow: 1, paddingTop: 3}}>
                Agregar Estacionamiento
            </Typography>
            <NuevoEstacionamiento label="Agregar" datos={null}/>
        </Container>
    </Paper>
    )
}
