import * as React from 'react';
import { useNavigate } from 'react-router-dom';
import Container from '@mui/material/Container';
import Grid from '@mui/material/Grid';
import Button from '@mui/material/Button';
import Paper from '@mui/material/Paper';
import CssBaseline from '@mui/material/CssBaseline';
import TextField from '@mui/material/TextField';
import FormControlLabel from '@mui/material/FormControlLabel';
import Checkbox from '@mui/material/Checkbox';
import Link from '@mui/material/Link';
import Box from '@mui/material/Box';
import Typography from '@mui/material/Typography';
import imagen from "../resource/tecsj.jpg";
import logo from "../resource/iconoparqueatec.png";


export default function Login() {
    const history = useNavigate();
    const handleSubmit = (event) => {
        event.preventDefault();
        const data = new FormData(event.currentTarget);
        console.log({
          email: data.get('email'),
          password: data.get('password'),
        });
        history("/home");
      };

  return (
    <Box minHeight={'100vh'} display="flex" backgroundColor='primary.dark' justifyContent="center" alignItems="center">
        <Paper elevation={3}  style={{borderRadius: 50}} sx={{marginLeft:5, marginRight:5, marginBottom:5, marginBlock:5}} >
          <Grid container spacing={2}>
              <Grid item xs={12} sm={6}>
                <Container 
                    sx={{
                      marginTop: 6,
                      display: 'flex',
                      flexDirection: 'column',
                      alignItems: 'center',
                    }}>
                  <Box sx={{marginTop: 2, display: 'flex', flexDirection: 'column', alignItems: 'center',}}>
                    <img 
                      src={logo}   
                      width="241px" 
                      height="78px"
                      alt='Logo' 
                    />
                  </Box>
                  <Box sx={{marginTop: 4, display: 'flex', flexDirection: 'column', alignItems: 'center',}}>
                    <img
                      src={imagen}
                      width="265px" 
                      height="175px" 
                      alt='Imagen' 
                      style={{borderRadius: 43}}
                    />
                  </Box>
                </Container>
              </Grid>              
              <Grid item xs={12} sm={6}>
                <Container component="main" maxWidth="xs" sx={{marginBottom: 5, display: 'flex', flexDirection: 'column', alignItems: 'center',}}>
                  <CssBaseline />
                  <Box
                    sx={{
                      marginTop: 8,
                      display: 'flex',
                      flexDirection: 'column',
                      alignItems: 'center',
                    }}
                  >

                    <Typography component="h1" variant="h5">
                      Iniciar Sesion
                    </Typography>
                    <Box component="form" onSubmit={handleSubmit} noValidate sx={{ mt: 1 }}>
                      <TextField
                        margin="normal"
                        required
                        fullWidth
                        id="email"
                        label="Email Address"
                        name="email"
                        autoComplete="email"
                        autoFocus
                      />
                      <TextField
                        margin="normal"
                        required
                        fullWidth
                        name="password"
                        label="Password"
                        type="password"
                        id="password"
                        autoComplete="current-password"
                      />
                      <FormControlLabel
                        control={<Checkbox value="remember" color="primary" />}
                        label="Remember me"
                      />
                      
                      <Button
                        type="submit"
                        fullWidth
                        variant="contained"
                        sx={{ mt: 3, mb: 2 }}
                        style={{borderRadius: 43}}
                      >
                        Sign In
                      </Button>
                      <Grid container>
                        <Grid item xs>
                          <Link href="#" variant="body2">
                            Forgot password?
                          </Link>
                        </Grid>
                        <Grid item >
                          <Link href="#" variant="body2">
                            {"Don't have an account? Sign Up"}
                          </Link>
                        </Grid>
                      </Grid>
                    </Box>
                  </Box>
                </Container>
              </Grid>
            </Grid>  
        </Paper>
    </Box>
  );
}