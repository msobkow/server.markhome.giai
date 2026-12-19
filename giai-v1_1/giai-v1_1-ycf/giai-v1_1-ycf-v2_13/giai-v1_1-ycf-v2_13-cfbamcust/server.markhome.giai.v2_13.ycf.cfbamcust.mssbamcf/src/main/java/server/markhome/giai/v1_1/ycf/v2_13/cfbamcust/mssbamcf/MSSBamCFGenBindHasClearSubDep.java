/*
 *	MSS Code Factory CFBam 2.13 Business Application Model
 *
 *	Copyright 2020-2026 Mark Stephen Sobkow
 *
 *		This file is part of MSS Code Factory.
 *
 *		MSS Code Factory is available under dual commercial license from Mark Stephen
 *		Sobkow, or under the terms of the GNU General Public License, Version 3 or later.
 *
 *	    MSS Code Factory is free software: you can redistribute it and/or modify
 *	    it under the terms of the GNU General Public License as published by
 *	    the Free Software Foundation, either version 3 of the License, or
 *	    (at your option) any later version.
 *
 *		As a special exception, Mark Sobkow gives you permission to link this library
 *		with independent modules to produce an executable, provided that none of them
 *		conflict with the intent of the GPLv3; that is, you are not allowed to invoke
 *		the methods of this library from non-GPLv3-compatibly licensed code. You may not
 *		implement an LPGLv3 "wedge" to try to bypass this restriction. That said, code which
 *		does not rely on this library is free to specify whatever license its authors decide
 *		to use. Mark Sobkow specifically rejects the infectious nature of the GPLv3, and
 *		considers the mere act of including GPLv3 modules in an executable to be perfectly
 *		reasonable given tools like modern Java's single-jar deployment options.
 *
 *	    MSS Code Factory is distributed in the hope that it will be useful,
 *	    but WITHOUT ANY WARRANTY; without even the implied warranty of
 *	    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *	    GNU General Public License for more details.
 *
 *	    You should have received a copy of the GNU General Public License
 *	    along with MSS Code Factory.  If not, see <https://www.gnu.org/licenses/>.
 *
 *	Donations to support MSS Code Factory can be made at
 *	https://www.paypal.com/paypalme/MarkSobkow
 *
 *	Please contact Mark Stephen Sobkow at mark.sobkow@gmail.com for commercial licensing.
 */

 *	MSS Code Factory CFBam 2.13 Business Application Model
 *	MSS Code Factory CFBam 2.13 Business Application Model
 *
 *	Copyright 2020-2026 Mark Stephen Sobkow
 *
 *		This file is part of MSS Code Factory.
 *
 *		MSS Code Factory is available under dual commercial license from Mark Stephen
 *		Sobkow, or under the terms of the GNU General Public License, Version 3 or later.
 *
 *	    MSS Code Factory is free software: you can redistribute it and/or modify
 *	    it under the terms of the GNU General Public License as published by
 *	    the Free Software Foundation, either version 3 of the License, or
 *	    (at your option) any later version.
 *
 *		As a special exception, Mark Sobkow gives you permission to link this library
 *		with independent modules to produce an executable, provided that none of them
 *		conflict with the intent of the GPLv3; that is, you are not allowed to invoke
 *		the methods of this library from non-GPLv3-compatibly licensed code. You may not
 *		implement an LPGLv3 "wedge" to try to bypass this restriction. That said, code which
 *		does not rely on this library is free to specify whatever license its authors decide
 *		to use. Mark Sobkow specifically rejects the infectious nature of the GPLv3, and
 *		considers the mere act of including GPLv3 modules in an executable to be perfectly
 *		reasonable given tools like modern Java's single-jar deployment options.
 *
 *	    MSS Code Factory is distributed in the hope that it will be useful,
 *	    but WITHOUT ANY WARRANTY; without even the implied warranty of
 *	    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *	    GNU General Public License for more details.
 *
 *	    You should have received a copy of the GNU General Public License
 *	    along with MSS Code Factory.  If not, see <https://www.gnu.org/licenses/>.
 *
 *	Donations to support MSS Code Factory can be made at
 *	https://www.paypal.com/paypalme/MarkSobkow
 *
 *	Please contact Mark Stephen Sobkow at mark.sobkow@gmail.com for commercial licensing.
 */

 *	MSS Code Factory CFBam 2.13 Business Application Model
 *	MSS Code Factory CFBam 2.13 Business Application Model
 *
 *	Copyright 2020-2026 Mark Stephen Sobkow
 *
 *		This file is part of MSS Code Factory.
 *
 *		MSS Code Factory is available under dual commercial license from Mark Stephen
 *		Sobkow, or under the terms of the GNU General Public License, Version 3 or later.
 *
 *	    MSS Code Factory is free software: you can redistribute it and/or modify
 *	    it under the terms of the GNU General Public License as published by
 *	    the Free Software Foundation, either version 3 of the License, or
 *	    (at your option) any later version.
 *
 *		As a special exception, Mark Sobkow gives you permission to link this library
 *		with independent modules to produce an executable, provided that none of them
 *		conflict with the intent of the GPLv3; that is, you are not allowed to invoke
 *		the methods of this library from non-GPLv3-compatibly licensed code. You may not
 *		implement an LPGLv3 "wedge" to try to bypass this restriction. That said, code which
 *		does not rely on this library is free to specify whatever license its authors decide
 *		to use. Mark Sobkow specifically rejects the infectious nature of the GPLv3, and
 *		considers the mere act of including GPLv3 modules in an executable to be perfectly
 *		reasonable given tools like modern Java's single-jar deployment options.
 *
 *	    MSS Code Factory is distributed in the hope that it will be useful,
 *	    but WITHOUT ANY WARRANTY; without even the implied warranty of
 *	    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *	    GNU General Public License for more details.
 *
 *	    You should have received a copy of the GNU General Public License
 *	    along with MSS Code Factory.  If not, see <https://www.gnu.org/licenses/>.
 *
 *	Donations to support MSS Code Factory can be made at
 *	https://www.paypal.com/paypalme/MarkSobkow
 *
 *	Please contact Mark Stephen Sobkow at mark.sobkow@gmail.com for commercial licensing.
 */

 *	MSS Code Factory CFBam 2.13 Business Application Model

import java.util.Iterator;
import java.util.SortedMap;

import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cfcore.MssCF.*;
import org.msscf.msscf.v2_13.cfbam.CFBamObj.*;

public class MSSBamCFGenBindHasClearSubDep
	extends MssCFGenBindObj
{
	private static final long serialVersionUID = 1L;

	public MSSBamCFGenBindHasClearSubDep() {
		super();
	}

	public MSSBamCFGenBindHasClearSubDep(
		MSSBamCFEngine argSchema,
		String toolset,
		String scopeDefClassName,
		String genDefClassName,
		String itemName)
	{
		super( argSchema, toolset, scopeDefClassName, genDefClassName, itemName);
	}

	public String expandBody( MssCFGenContext genContext ) {
		ICFLibAnyObj genDef;
		final String S_ProcName = "expandBody";
		final String S_Yes = "yes";
		final String S_No = "no";

		if (genContext == null) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				1,
				"genContext" );
		}

		genDef = genContext.getGenDef();
		if (genDef == null) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				0,
				"genContext.GenDef" );
		}

		String ret;
		if( genDef instanceof ICFBamClearTopDepObj ) {
			ICFBamClearTopDepObj topDep = (ICFBamClearTopDepObj)genDef;
			Iterator<ICFBamClearSubDep1Obj> iter = topDep.getOptionalComponentsClearDep().iterator();
			if( iter.hasNext() ) {
				ret = S_Yes;
			}
			else {
				ret = S_No;
			}
		}
		else if( genDef instanceof ICFBamClearSubDep1Obj ) {
			ICFBamClearSubDep1Obj subDep = (ICFBamClearSubDep1Obj)genDef;
			Iterator<ICFBamClearSubDep2Obj> iter = subDep.getOptionalComponentsClearDep().iterator();
			if( iter.hasNext() ) {
				ret = S_Yes;
			}
			else {
				ret = S_No;
			}
		}
		else if( genDef instanceof ICFBamClearSubDep2Obj ) {
			ICFBamClearSubDep2Obj subDep = (ICFBamClearSubDep2Obj)genDef;
			Iterator<ICFBamClearSubDep3Obj> iter = subDep.getOptionalComponentsClearDep().iterator();
			if( iter.hasNext() ) {
				ret = S_Yes;
			}
			else {
				ret = S_No;
			}
		}
		else if( genDef instanceof ICFBamClearSubDep3Obj ) {
			ret = S_No;
		}
		else {
			throw new CFLibUnsupportedClassException( getClass(),
				S_ProcName,
				"genContext.GenDef",
				genDef,
				"ICFBamClearTopDepObj, ICFBamClearSubDep1Obj, ICFBamClearSubDep2Obj, ICFBamClearSubDep3Obj" );
		}

		return( ret );
	}
}
