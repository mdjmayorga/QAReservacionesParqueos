import Container from '@mui/material/Container';
import Button from '@mui/material/Button';

export default function ButtonSubmint({label})
{
    return (
        <Container sx={{display:"flex", justifyContent: 'flex-end' }}>
            <Button
                type="submit"
                size='large'
                variant="contained"
                sx={{ mt: 3, mb: 2, align: "center" }}
                style={{borderRadius: 43}}>
                    {label}
            </Button>
        </Container>
    )
}