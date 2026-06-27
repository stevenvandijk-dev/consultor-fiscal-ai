# Important: enable HttpClient

Angular standalone apps need HttpClient provided. In `src/app/app.config.ts`, add
`provideHttpClient()` to the providers array:

```ts
import { ApplicationConfig } from '@angular/core';
import { provideHttpClient } from '@angular/common/http';
// ...other imports

export const appConfig: ApplicationConfig = {
  providers: [
    provideHttpClient(),
    // ...existing providers
  ],
};
```

Without this, the TaxService HTTP call will fail with a "no provider for HttpClient" error.
