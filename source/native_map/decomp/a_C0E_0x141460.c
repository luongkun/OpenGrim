__int64 *__fastcall sub_46EF35C31460(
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
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        void *a51,
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+308h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2F10D;
      a5 = &unk_46EF43E2F32D;
      a6 = sub_46EF36B0C180;
      a7 = &unk_46EF43E2F3F2;
      a8 = &unk_46EF43E390B0;
      a9 = sub_46EF36B0DCC0;
      a10 = &unk_46EF43E2EDFF;
      a11 = &unk_46EF43E390D0;
      a12 = sub_46EF36B0E270;
      a13 = &unk_46EF43E2F33C;
      a14 = &unk_46EF43E39100;
      a15 = sub_46EF36B0E440;
      a16 = &unk_46EF43E2E58B;
      a17 = &unk_46EF43E39130;
      a18 = sub_46EF36B0E610;
      a19 = &unk_46EF43E2F10D;
      a20 = &unk_46EF43E33640;
      a21 = sub_46EF36B0E7E0;
      a22 = &unk_46EF43E2E56C;
      a23 = &unk_46EF43E2F510;
      a24 = sub_46EF36B0EA30;
      a25 = &unk_46EF43E2E56E;
      a26 = &unk_46EF43E39160;
      a27 = sub_46EF36B0EC10;
      a28 = &unk_46EF43E2EDFF;
      a29 = &unk_46EF43E39180;
      a30 = sub_46EF36B0EE40;
      a31 = &unk_46EF43E2E8A2;
      a32 = &unk_46EF43E391A0;
      a33 = sub_46EF36B0F070;
      a34 = &unk_46EF43E2E75B;
      a35 = &unk_46EF43E2E713;
      a36 = sub_46EF36B0F2A0;
      a37 = &unk_46EF43E2E81E;
      a38 = &unk_46EF43E2E564;
      a39 = sub_46EF36B0F490;
      a40 = &unk_46EF43E2EF7E;
      a41 = &unk_46EF43E2EF90;
      a42 = sub_46EF36B0F650;
      a43 = &unk_46EF43E2EF75;
      a44 = &unk_46EF43E2E713;
      a45 = sub_46EF36B11CD0;
      a46 = &unk_46EF43E2F3A1;
      a47 = &unk_46EF43E391BC;
      a48 = sub_46EF36B11E90;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E229;
      a51 = &unk_46EF36B11F70;
      a52 = &unk_46EF43E2E587;
      a53 = &unk_46EF43E2E238;
      a54 = sub_46EF36B11F80;
      a55 = &unk_46EF43E2E354;
      a56 = &unk_46EF43E2E23E;
      a57 = sub_46EF36B12FA0;
      a58 = &unk_46EF43E2E612;
      a59 = &unk_46EF43E2E250;
      a60 = sub_46EF36B14380;
      a61 = &unk_46EF43E2E2C0;
      a62 = &unk_46EF43E2E270;
      a63 = sub_46EF36B14B60;
      a64 = &unk_46EF43E2E354;
      STACK[0x4F0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x4F8] = (unsigned __int64)sub_46EF36B14FE0;
      STACK[0x500] = (unsigned __int64)&unk_46EF43E2E562;
      STACK[0x508] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x510] = (unsigned __int64)sub_46EF36B153C0;
      STACK[0x518] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x520] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x528] = (unsigned __int64)sub_46EF36B173A0;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x538] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x540] = (unsigned __int64)sub_46EF36B17B20;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E2E56A;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x558] = (unsigned __int64)sub_46EF36B17F80;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x568] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x570] = (unsigned __int64)sub_46EF36B1B4A0;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x588] = (unsigned __int64)sub_46EF36B1D2B0;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5A0] = (unsigned __int64)sub_46EF36B1D960;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E391D0;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x5B8] = (unsigned __int64)sub_46EF36B1EB20;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            29);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
