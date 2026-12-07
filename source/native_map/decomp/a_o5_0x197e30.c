__int64 *__fastcall sub_46EF35C87E30(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)())
{
  __int64 *result; // rax
  __int64 v10; // rdx
  __int64 v11; // rsi
  void *v12; // [rsp+78h] [rbp+20h] BYREF

  result = a2;
  v10 = *a3;
  if ( *a3 != 0 )
  {
    v11 = *result;
    if ( *result != 0 )
    {
      v12 = &unk_46EF43E2E227;
      a5 = &unk_46EF43E2EC80;
      a6 = sub_46EF3D7A7F50;
      a7 = &unk_46EF43E44360;
      a8 = &unk_46EF43E2E23E;
      a9 = sub_46EF3D7A8760;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v11 + 1720LL))(
                            v11,
                            v10,
                            &v12,
                            2);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v11 + 1824LL))(v11);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v11 + 128LL))(v11);
      }
    }
  }
  return result;
}
