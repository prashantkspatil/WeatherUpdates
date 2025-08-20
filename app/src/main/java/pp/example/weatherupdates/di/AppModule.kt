package pp.example.weatherupdates.di

import android.app.Application
import android.content.Context
import android.location.LocationManager
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import pp.example.weatherupdates.BuildConfig
import pp.example.weatherupdates.WeatherApp
import pp.example.weatherupdates.data.remote.WeatherApi
import pp.example.weatherupdates.data.repository.WeatherRepositoryImpl
import pp.example.weatherupdates.domain.repository.WeatherRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideWeatherApi(): WeatherApi {
        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val currentUrl = chain.request().url
                val newUrl = currentUrl.newBuilder().addQueryParameter("key", BuildConfig.API_KEY).build()
                val currentRequest = chain.request().newBuilder()
                val newRequest = currentRequest.url(newUrl).build()
                chain.proceed(newRequest)
            }
            .build()

        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create()
    }

    @Provides
    @Singleton
    fun provideMainApplication(@ApplicationContext context: Context): WeatherApp{
        return context as WeatherApp
    }

    @Provides
    @Singleton
    fun provideFusedLocationProviderClient(app: Application): FusedLocationProviderClient {
        return LocationServices.getFusedLocationProviderClient(app)
    }
}

@Module
@InstallIn(SingletonComponent::class)
internal interface RepositoryModule{
    @Binds
    fun bindRepository(repo: WeatherRepositoryImpl): WeatherRepository
}