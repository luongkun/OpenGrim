__int64 *__fastcall sub_46EF35C06DE0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        void *a6,
        void *a7,
        void *a8,
        void *a9)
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
      v12 = &unk_46EF43E2E717;
      a5 = &unk_46EF43E2FF90;
      a6 = &unk_46EF3BE26060;
      a7 = &unk_46EF43E2E85E;
      a8 = &unk_46EF43E33FB0;
      a9 = &unk_46EF3BE26070;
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
