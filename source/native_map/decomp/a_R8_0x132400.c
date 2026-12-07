__int64 *__fastcall sub_46EF35C22400(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)())
{
  __int64 *result; // rax
  __int64 v16; // rdx
  __int64 v17; // rsi
  void *v18; // [rsp+A8h] [rbp+20h] BYREF

  result = a2;
  v16 = *a3;
  if ( *a3 != 0 )
  {
    v17 = *result;
    if ( *result != 0 )
    {
      v18 = &unk_46EF43E2EF48;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF3FAAB1E0;
      a7 = &unk_46EF43E2EF75;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF3FAABAF0;
      a10 = &unk_46EF43E2EF7E;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF3FAAC490;
      a13 = &unk_46EF43E37A92;
      a14 = &unk_46EF43E31DB0;
      a15 = sub_46EF3FAACE60;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v17 + 1720LL))(
                            v17,
                            v16,
                            &v18,
                            4);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v17 + 1824LL))(v17);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v17 + 128LL))(v17);
      }
    }
  }
  return result;
}
