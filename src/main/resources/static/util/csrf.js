export const csrfToken = document.cookie
    .split(';')
    .find(value => value.startsWith('XSRF-TOKEN='))
    .substring('XSRF-TOKEN='.length);
export const csrfHeaderName = 'X-XSRF-TOKEN';
