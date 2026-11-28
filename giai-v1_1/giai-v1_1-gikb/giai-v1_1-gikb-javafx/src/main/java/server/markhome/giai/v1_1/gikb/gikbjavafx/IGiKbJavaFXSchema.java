// Description: Java 25 JavaFX Schema Interface for GiKb.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbjavafx;

import java.math.*;
import java.time.*;
import java.text.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/**
 *	The IGiKbJavaFXSchema defines the factory interface for the
 *	for the various panes and components used to construct a GUI interface
 *	using the JavaFX framework.
 */
public interface IGiKbJavaFXSchema
{
	IGiKbSchemaObj getSchema();
	void setSchema( IGiKbSchemaObj argSchema );

	String getClusterName();
	void setClusterName( String argClusterName );
	IGiKbClusterObj getClusterObj();

	String getTenantName();
	void setTenantName( String argTenantName );
	IGiKbTenantObj getTenantObj();

	String getSecUserName();
	void setSecUserName( String argSecUserName );
	IGiKbSecUserObj getSecUserObj();

	IGiKbSecSessionObj getSecSessionObj();

	public IGiKbJavaFXClusterFactory getClusterFactory();

	public IGiKbJavaFXDefClassFactory getDefClassFactory();

	public IGiKbJavaFXGelBoilerplateFactory getGelBoilerplateFactory();

	public IGiKbJavaFXGelBuiltinFactory getGelBuiltinFactory();

	public IGiKbJavaFXGelCacheFactory getGelCacheFactory();

	public IGiKbJavaFXGelCallFactory getGelCallFactory();

	public IGiKbJavaFXGelConstrainFactory getGelConstrainFactory();

	public IGiKbJavaFXGelCounterFactory getGelCounterFactory();

	public IGiKbJavaFXGelErrorFactory getGelErrorFactory();

	public IGiKbJavaFXGelExecutableFactory getGelExecutableFactory();

	public IGiKbJavaFXGelExpansionFactory getGelExpansionFactory();

	public IGiKbJavaFXGelInstructionFactory getGelInstructionFactory();

	public IGiKbJavaFXGelIteratorFactory getGelIteratorFactory();

	public IGiKbJavaFXGelModifierFactory getGelModifierFactory();

	public IGiKbJavaFXGelPopFactory getGelPopFactory();

	public IGiKbJavaFXGelPrefixLineFactory getGelPrefixLineFactory();

	public IGiKbJavaFXGelReferenceFactory getGelReferenceFactory();

	public IGiKbJavaFXGelSequenceFactory getGelSequenceFactory();

	public IGiKbJavaFXGelSpreadFactory getGelSpreadFactory();

	public IGiKbJavaFXGelSwitchFactory getGelSwitchFactory();

	public IGiKbJavaFXGelSwitchLimbFactory getGelSwitchLimbFactory();

	public IGiKbJavaFXGenBindFactory getGenBindFactory();

	public IGiKbJavaFXGenFileFactory getGenFileFactory();

	public IGiKbJavaFXGenItemFactory getGenItemFactory();

	public IGiKbJavaFXGenIteratorFactory getGenIteratorFactory();

	public IGiKbJavaFXGenReferenceFactory getGenReferenceFactory();

	public IGiKbJavaFXGenRuleFactory getGenRuleFactory();

	public IGiKbJavaFXGenTruncFactory getGenTruncFactory();

	public IGiKbJavaFXHostNodeFactory getHostNodeFactory();

	public IGiKbJavaFXRuleCartFactory getRuleCartFactory();

	public IGiKbJavaFXRuleTypeFactory getRuleTypeFactory();

	public IGiKbJavaFXSecAppFactory getSecAppFactory();

	public IGiKbJavaFXSecDeviceFactory getSecDeviceFactory();

	public IGiKbJavaFXSecFormFactory getSecFormFactory();

	public IGiKbJavaFXSecGroupFactory getSecGroupFactory();

	public IGiKbJavaFXSecGroupFormFactory getSecGroupFormFactory();

	public IGiKbJavaFXSecGrpIncFactory getSecGrpIncFactory();

	public IGiKbJavaFXSecGrpMembFactory getSecGrpMembFactory();

	public IGiKbJavaFXSecSessionFactory getSecSessionFactory();

	public IGiKbJavaFXSecUserFactory getSecUserFactory();

	public IGiKbJavaFXSysClusterFactory getSysClusterFactory();

	public IGiKbJavaFXTSecGroupFactory getTSecGroupFactory();

	public IGiKbJavaFXTSecGrpIncFactory getTSecGrpIncFactory();

	public IGiKbJavaFXTSecGrpMembFactory getTSecGrpMembFactory();

	public IGiKbJavaFXTenantFactory getTenantFactory();

	public IGiKbJavaFXToolFactory getToolFactory();

	public IGiKbJavaFXToolSetFactory getToolSetFactory();
}
