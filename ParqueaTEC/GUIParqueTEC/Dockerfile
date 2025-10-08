# pull official base image
FROM node:18.1.0-alpine
# set working directory
WORKDIR /app
# install app dependencies
COPY package.json .
RUN npm install  --save --legacy-peer-deps
# copia la data del  app
COPY . .
# start app
CMD ["npm", "start"]
