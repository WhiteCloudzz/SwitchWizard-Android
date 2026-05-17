package com.whitecloud.SwitchWizard.presentation.converter;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class ConverterViewModel_Factory implements Factory<ConverterViewModel> {
  @Override
  public ConverterViewModel get() {
    return newInstance();
  }

  public static ConverterViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ConverterViewModel newInstance() {
    return new ConverterViewModel();
  }

  private static final class InstanceHolder {
    private static final ConverterViewModel_Factory INSTANCE = new ConverterViewModel_Factory();
  }
}
